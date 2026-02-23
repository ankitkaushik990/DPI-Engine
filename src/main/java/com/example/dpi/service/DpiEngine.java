package com.example.dpi.service;

import com.example.dpi.model.Connection;
import com.example.dpi.model.AppType;
import com.example.dpi.model.ConnectionState;
import com.example.dpi.model.PacketAction;
import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;

@Service
public class DpiEngine {

    private final RedisService redisService;

    public DpiEngine(RedisService redisService) {
        this.redisService = redisService;
    }

    public void inspect(Connection connection, byte[] payload) {

        String data = new String(payload, StandardCharsets.UTF_8);

        // ---- App Classification ----
        if (data.contains("HTTP")) {
            connection.setAppType(AppType.HTTP);
        } else if (data.contains("HTTPS")) {
            connection.setAppType(AppType.HTTPS);
        }

        // ---- Extract Host Header Properly ----
        String[] lines = data.split("\\r?\\n");

        for (String line : lines) {
            if (line.toLowerCase().startsWith("host:")) {

                String sni = line.substring(5)
                        .trim()
                        .toLowerCase();   // normalize

                connection.setSni(sni);

                System.out.println("Extracted domain: [" + sni + "]");

                // ---- Redis Check ----
                if (redisService.isBlocked(sni)) {
                    System.out.println("BLOCKED by Redis");
                    connection.setAction(PacketAction.DENY);
                } else {
                    System.out.println("ALLOWED");
                    connection.setAction(PacketAction.ALLOW);
                }

                break;
            }
        }

        connection.setState(ConnectionState.CLASSIFIED);
    }
}