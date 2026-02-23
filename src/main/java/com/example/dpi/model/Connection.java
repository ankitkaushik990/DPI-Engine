package com.example.dpi.model;

import java.time.Instant;

public class Connection {

    private final FiveTuple fiveTuple;

    private long packetsIn = 0;
    private long packetsOut = 0;
    private long bytesIn = 0;
    private long bytesOut = 0;

    private Instant firstSeen;
    private Instant lastSeen;
    private String sni;

    private ConnectionState state = ConnectionState.NEW;
    private AppType appType = AppType.UNKNOWN;
    private PacketAction action = PacketAction.ALLOW;

    public Connection(FiveTuple fiveTuple) {
        this.fiveTuple = fiveTuple;
        this.firstSeen = Instant.now();
        this.lastSeen = Instant.now();
    }

    public void incrementPacketsIn() { packetsIn++; }
    public void incrementPacketsOut() { packetsOut++; }

    public void addBytesIn(long bytes) { bytesIn += bytes; }
    public void addBytesOut(long bytes) { bytesOut += bytes; }

    public String getSni() { return sni; }
    public void setSni(String sni) { this.sni = sni; }

    public FiveTuple getFiveTuple() { return fiveTuple; }

    public Instant getFirstSeen() { return firstSeen; }
    public Instant getLastSeen() { return lastSeen; }

    public void setLastSeen(Instant lastSeen) { this.lastSeen = lastSeen; }

    public ConnectionState getState() { return state; }
    public void setState(ConnectionState state) { this.state = state; }

    public AppType getAppType() { return appType; }
    public void setAppType(AppType appType) { this.appType = appType; }

    public PacketAction getAction() { return action; }
    public void setAction(PacketAction action) { this.action = action; }
}