package com.example.dpi.service;

import com.example.dpi.model.ParsedPacket;

public class PacketParser {

    private static final int ETH_HEADER_LEN = 14;
    private static final int MIN_IP_HEADER_LEN = 20;
    private static final int MIN_TCP_HEADER_LEN = 20;
    private static final int UDP_HEADER_LEN = 8;

    public static boolean parse(byte[] data, ParsedPacket parsed) {

        int offset = 0;

        if (data.length < ETH_HEADER_LEN) {
            return false;
        }

        // Ethernet
        parsed.destMac = macToString(data, 0);
        parsed.srcMac = macToString(data, 6);
        parsed.etherType = readUint16(data, 12);

        offset = ETH_HEADER_LEN;

        // Only IPv4
        if (parsed.etherType != 0x0800) {
            return false;
        }

        // IP parsing
        if (data.length < offset + MIN_IP_HEADER_LEN) {
            return false;
        }

        int versionIhl = data[offset] & 0xFF;
        parsed.ipVersion = (versionIhl >> 4) & 0x0F;
        int ihl = versionIhl & 0x0F;

        if (parsed.ipVersion != 4) {
            return false;
        }

        int ipHeaderLen = ihl * 4;
        if (data.length < offset + ipHeaderLen) {
            return false;
        }

        parsed.ttl = data[offset + 8] & 0xFF;
        parsed.protocol = data[offset + 9] & 0xFF;

        parsed.srcIp = readUint32(data, offset + 12);
        parsed.destIp = readUint32(data, offset + 16);

        parsed.hasIp = true;
        offset += ipHeaderLen;

        // TCP
        if (parsed.protocol == 6) {
            if (data.length < offset + MIN_TCP_HEADER_LEN) {
                return false;
            }

            parsed.srcPort = readUint16(data, offset);
            parsed.destPort = readUint16(data, offset + 2);
            parsed.seqNumber = readUint32(data, offset + 4);
            parsed.ackNumber = readUint32(data, offset + 8);

            int dataOffset = (data[offset + 12] >> 4) & 0x0F;
            int tcpHeaderLen = dataOffset * 4;

            parsed.tcpFlags = data[offset + 13] & 0xFF;

            if (data.length < offset + tcpHeaderLen) {
                return false;
            }

            parsed.hasTcp = true;
            offset += tcpHeaderLen;

        }
        // UDP
        else if (parsed.protocol == 17) {
            if (data.length < offset + UDP_HEADER_LEN) {
                return false;
            }

            parsed.srcPort = readUint16(data, offset);
            parsed.destPort = readUint16(data, offset + 2);

            parsed.hasUdp = true;
            offset += UDP_HEADER_LEN;
        }

        // Payload
        if (offset < data.length) {
            parsed.payloadOffset = offset;
            parsed.payloadLength = data.length - offset;
        } else {
            parsed.payloadOffset = 0;
            parsed.payloadLength = 0;
        }

        return true;
    }

    // ----------------- Helpers -----------------

    private static int readUint16(byte[] data, int offset) {
        return ((data[offset] & 0xFF) << 8) |
                (data[offset + 1] & 0xFF);
    }

    private static long readUint32(byte[] data, int offset) {
        return ((long)(data[offset] & 0xFF) << 24) |
                ((long)(data[offset + 1] & 0xFF) << 16) |
                ((long)(data[offset + 2] & 0xFF) << 8) |
                ((long)(data[offset + 3] & 0xFF));
    }

    private static String macToString(byte[] data, int offset) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 6; i++) {
            if (i > 0) sb.append(":");
            sb.append(String.format("%02x", data[offset + i]));
        }
        return sb.toString();
    }
}