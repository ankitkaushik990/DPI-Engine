package com.example.dpi.service;

import java.nio.charset.StandardCharsets;
import java.util.Optional;

public class DnsExtractor {

    public static Optional<String> extract(byte[] payload, int offset, int length) {

        // DNS header is 12 bytes minimum
        if (length < 12) return Optional.empty();

        int qdCount = readUint16(payload, offset + 4);

        if (qdCount == 0) return Optional.empty();

        int ptr = offset + 12;
        int end = offset + length;

        StringBuilder domain = new StringBuilder();

        while (ptr < end) {

            int labelLength = payload[ptr] & 0xFF;

            if (labelLength == 0) {
                ptr++;
                break;
            }

            // Prevent compression pointer (we ignore compressed DNS)
            if ((labelLength & 0xC0) == 0xC0) {
                return Optional.empty();
            }

            ptr++;

            if (ptr + labelLength > end) {
                return Optional.empty();
            }

            if (domain.length() > 0) {
                domain.append(".");
            }

            domain.append(new String(payload, ptr, labelLength, StandardCharsets.US_ASCII));

            ptr += labelLength;
        }

        if (domain.length() == 0) {
            return Optional.empty();
        }

        return Optional.of(domain.toString());
    }

    private static int readUint16(byte[] data, int offset) {
        return ((data[offset] & 0xFF) << 8) |
                (data[offset + 1] & 0xFF);
    }
}