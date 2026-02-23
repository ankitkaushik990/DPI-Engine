package com.example.dpi.model;

public class PacketJob {

    private long packetId;
    private FiveTuple tuple;
    private byte[] data;

    private int ethOffset;
    private int ipOffset;
    private int transportOffset;
    private int payloadOffset;
    private int payloadLength;

    private int tcpFlags;

    private long tsSec;
    private long tsUsec;

    public PacketJob(long packetId, FiveTuple tuple, byte[] data) {
        this.packetId = packetId;
        this.tuple = tuple;
        this.data = data;
    }

    // Add getters later
}