package com.example.dpi.model;

import java.util.Objects;

/**
 * Represents the 5-tuple that uniquely identifies a network flow:
 * srcIp, dstIp, srcPort, dstPort, protocol
 */
public class FiveTuple {

    private final String srcIp;
    private final String dstIp;
    private final int srcPort;
    private final int dstPort;
    private final String protocol; // "TCP", "UDP"

    public FiveTuple(String srcIp, String dstIp, int srcPort, int dstPort, String protocol) {
        this.srcIp = srcIp;
        this.dstIp = dstIp;
        this.srcPort = srcPort;
        this.dstPort = dstPort;
        this.protocol = protocol != null ? protocol.toUpperCase() : "UNKNOWN";
    }

    public FiveTuple reverse() {
        return new FiveTuple(dstIp, srcIp, dstPort, srcPort, protocol);
    }

    // Getters
    public String getSrcIp() { return srcIp; }
    public String getDstIp() { return dstIp; }
    public int getSrcPort() { return srcPort; }
    public int getDstPort() { return dstPort; }
    public String getProtocol() { return protocol; }

    // Proper equals using Objects.equals
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof FiveTuple)) return false;
        FiveTuple other = (FiveTuple) o;

        return srcPort == other.srcPort &&
                dstPort == other.dstPort &&
                Objects.equals(srcIp, other.srcIp) &&
                Objects.equals(dstIp, other.dstIp) &&
                Objects.equals(protocol, other.protocol);
    }

    @Override
    public int hashCode() {
        return Objects.hash(srcIp, dstIp, srcPort, dstPort, protocol);
    }

    @Override
    public String toString() {
        return srcIp + ":" + srcPort +
                " -> " +
                dstIp + ":" + dstPort +
                " (" + protocol + ")";
    }
}