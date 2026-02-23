package com.example.dpi.service;

import java.nio.charset.StandardCharsets;
import java.util.Optional;

public class TlsSniExtractor {

    private static final int CONTENT_TYPE_HANDSHAKE = 0x16;
    private static final int HANDSHAKE_CLIENT_HELLO = 0x01;
    private static final int EXTENSION_SNI = 0x0000;
    private static final int SNI_TYPE_HOSTNAME = 0x00;

    public static Optional<String> extract(byte[] payload, int offset, int length) {

        if (!isTlsClientHello(payload, offset, length)) {
            return Optional.empty();
        }

        int ptr = offset;

        // Skip TLS record header (5 bytes)
        ptr += 5;

        // Handshake length (3 bytes)
        int handshakeLength = readUint24(payload, ptr + 1);
        ptr += 4;

        // Client version (2 bytes)
        ptr += 2;

        // Random (32 bytes)
        ptr += 32;

        if (ptr >= offset + length) return Optional.empty();

        // Session ID
        int sessionIdLength = payload[ptr] & 0xFF;
        ptr += 1 + sessionIdLength;

        if (ptr + 2 > offset + length) return Optional.empty();

        // Cipher suites
        int cipherSuitesLength = readUint16(payload, ptr);
        ptr += 2 + cipherSuitesLength;

        if (ptr >= offset + length) return Optional.empty();

        // Compression methods
        int compressionLength = payload[ptr] & 0xFF;
        ptr += 1 + compressionLength;

        if (ptr + 2 > offset + length) return Optional.empty();

        // Extensions
        int extensionsLength = readUint16(payload, ptr);
        ptr += 2;

        int extensionsEnd = ptr + extensionsLength;
        if (extensionsEnd > offset + length) {
            extensionsEnd = offset + length;
        }

        while (ptr + 4 <= extensionsEnd) {

            int extensionType = readUint16(payload, ptr);
            int extensionLength = readUint16(payload, ptr + 2);
            ptr += 4;

            if (ptr + extensionLength > extensionsEnd) break;

            if (extensionType == EXTENSION_SNI) {

                if (extensionLength < 5) break;

                int sniListLength = readUint16(payload, ptr);
                if (sniListLength < 3) break;

                int sniType = payload[ptr + 2] & 0xFF;
                int sniLength = readUint16(payload, ptr + 3);

                if (sniType != SNI_TYPE_HOSTNAME) break;
                if (sniLength > extensionLength - 5) break;

                int sniStart = ptr + 5;
                if (sniStart + sniLength > payload.length) break;

                String sni = new String(payload, sniStart, sniLength, StandardCharsets.UTF_8);
                return Optional.of(sni);
            }

            ptr += extensionLength;
        }

        return Optional.empty();
    }

    public static boolean isTlsClientHello(byte[] payload, int offset, int length) {

        if (length < 9) return false;

        if ((payload[offset] & 0xFF) != CONTENT_TYPE_HANDSHAKE) return false;

        int version = readUint16(payload, offset + 1);
        if (version < 0x0300 || version > 0x0304) return false;

        int recordLength = readUint16(payload, offset + 3);
        if (recordLength > length - 5) return false;

        if ((payload[offset + 5] & 0xFF) != HANDSHAKE_CLIENT_HELLO) return false;

        return true;
    }

    private static int readUint16(byte[] data, int offset) {
        return ((data[offset] & 0xFF) << 8) |
                (data[offset + 1] & 0xFF);
    }

    private static int readUint24(byte[] data, int offset) {
        return ((data[offset] & 0xFF) << 16) |
                ((data[offset + 1] & 0xFF) << 8) |
                (data[offset + 2] & 0xFF);
    }
}