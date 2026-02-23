package com.example.dpi.service;

import com.example.dpi.model.*;
import lombok.Getter;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.util.concurrent.CompletableFuture;

@Service
public class PacketProcessor {

    @Getter
    private final ConnectionTracker tracker;
    private final DpiEngine dpiEngine;

    public PacketProcessor(ConnectionTracker tracker, DpiEngine dpiEngine) {
        this.tracker = tracker;
        this.dpiEngine = dpiEngine;
    }

    @Async
    public CompletableFuture<PacketAction> processPacket(
            FiveTuple tuple,
            byte[] payload,
            long packetSize,
            boolean outbound) {

        Connection connection = tracker.getOrCreateConnection(tuple);

        tracker.updateStats(connection, packetSize, outbound);

        if (connection.getState() == ConnectionState.NEW) {
            dpiEngine.inspect(connection, payload);
        }

        return CompletableFuture.completedFuture(connection.getAction());
    }
}