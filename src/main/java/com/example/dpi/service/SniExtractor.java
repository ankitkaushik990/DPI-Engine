package com.example.dpi.service;

import org.springframework.stereotype.Service;

@Service
public class SniExtractor {

    public String extractSni(byte[] payload) {

        try {
            if (payload.length < 43) return null;

            // TLS handshake record
            if (payload[0] != 0x16) return null;

            int pos = 43; // Skip record header + handshake header basic parts

            while (pos + 4 < payload.length) {

                int extensionType = ((payload[pos] & 0xff) << 8) | (payload[pos + 1] & 0xff);
                int extensionLength = ((payload[pos + 2] & 0xff) << 8) | (payload[pos + 3] & 0xff);

                pos += 4;

                // SNI extension type = 0x0000
                if (extensionType == 0x0000) {

                    int sniLength = ((payload[pos + 3] & 0xff) << 8) | (payload[pos + 4] & 0xff);
                    return new String(payload, pos + 5, sniLength);
                }

                pos += extensionLength;
            }

        } catch (Exception ignored) {}

        return null;
    }
}