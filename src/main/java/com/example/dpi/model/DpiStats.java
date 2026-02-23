package com.example.dpi.model;

import java.util.concurrent.atomic.AtomicLong;

/**
 * Tracks global DPI statistics
 */
public class DpiStats {

    private final AtomicLong totalPackets = new AtomicLong(0);
    private final AtomicLong totalBytes = new AtomicLong(0);
    private final AtomicLong activeConnections = new AtomicLong(0);

    public DpiStats() {}

    // ---------------- Atomic getters ----------------
    public long getTotalPackets() {
        return totalPackets.get();
    }

    public long getTotalBytes() {
        return totalBytes.get();
    }

    public long getActiveConnections() {
        return activeConnections.get();
    }

    // ---------------- Atomic increment methods ----------------
    public void incrementTotalPackets() {
        totalPackets.incrementAndGet();
    }

    public void addTotalBytes(long bytes) {
        totalBytes.addAndGet(bytes);
    }

    public void setActiveConnections(long count) {
        activeConnections.set(count);
    }
}