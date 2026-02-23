package com.example.dpi.service;

import com.example.dpi.model.*;

import org.springframework.stereotype.Service;

import java.util.Set;

@Service
public class RuleManager {

    private final Set<String> blockedDomains = Set.of(
            "facebook.com",
            "malware.com"
    );

    public PacketAction evaluate(Connection connection) {

        // 🔐 Block based on SNI
        if (connection.getSni() != null) {

            for (String blocked : blockedDomains) {
                if (connection.getSni().contains(blocked)) {
                    return PacketAction.BLOCK;
                }
            }
        }

        return PacketAction.ALLOW;
    }
}