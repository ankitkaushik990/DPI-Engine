package com.example.dpi.service;

import java.nio.charset.StandardCharsets;
import java.util.Optional;

public class HttpHostExtractor {

    private static final String[] HTTP_METHODS = {
            "GET", "POST", "HEAD", "PUT", "DELETE",
            "OPTIONS", "PATCH", "CONNECT", "TRACE"
    };

    public static Optional<String> extract(byte[] payload, int offset, int length) {

        if (!looksLikeHttp(payload, offset, length)) {
            return Optional.empty();
        }

        String data = new String(payload, offset, length, StandardCharsets.US_ASCII);

        // Split headers
        String[] lines = data.split("\r\n");

        for (String line : lines) {

            if (line.toLowerCase().startsWith("host:")) {

                String host = line.substring(5).trim();

                if (!host.isEmpty()) {
                    return Optional.of(host);
                }
            }
        }

        return Optional.empty();
    }

    private static boolean looksLikeHttp(byte[] payload, int offset, int length) {

        if (length < 4) return false;

        String prefix = new String(payload, offset, Math.min(length, 10), StandardCharsets.US_ASCII);

        for (String method : HTTP_METHODS) {
            if (prefix.startsWith(method + " ")) {
                return true;
            }
        }

        return false;
    }
}