package com.example.dpi.service;

import com.example.dpi.model.*;
import lombok.Getter;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class ConnectionTracker {

    // Thread-safe map of all connections
    private final Map<FiveTuple, Connection> connectionMap = new ConcurrentHashMap<>();

    @Getter
    private final DpiStats stats = new DpiStats();

    /**
     * Get existing connection or create a new one
     */
    public Connection getOrCreateConnection(FiveTuple tuple) {
        return connectionMap.computeIfAbsent(tuple, t -> new Connection(t));
    }

    /**
     * Update connection stats
     */
    public void updateStats(Connection connection, long packetSize, boolean outbound) {
        if (outbound) {
            connection.incrementPacketsOut();
            connection.addBytesOut(packetSize);
        } else {
            connection.incrementPacketsIn();
            connection.addBytesIn(packetSize);
        }

        // Update last seen timestamp
        connection.setLastSeen(Instant.now());

        // Update global stats atomically
        stats.incrementTotalPackets();
        stats.addTotalBytes(packetSize);
        stats.setActiveConnections(connectionMap.size());
    }

    /**
     * Remove a connection
     */
    public void removeConnection(FiveTuple tuple) {
        connectionMap.remove(tuple);
        stats.setActiveConnections(connectionMap.size());
    }

    /**
     * Get all connections
     */
    public Map<FiveTuple, Connection> getAllConnections() {
        return connectionMap;
    }

    /**
     * Get total active connections
     */
    public int getActiveCount() {
        return connectionMap.size();
    }
}