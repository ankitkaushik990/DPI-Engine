package com.example.dpi.dto;

public class PacketRequest {

    public String srcIp;
    public String dstIp;
    public int srcPort;
    public int dstPort;
    public String protocol;
    public String payload;   // plain string for testing
    public boolean outbound;
}