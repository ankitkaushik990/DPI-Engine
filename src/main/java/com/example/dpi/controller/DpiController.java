package com.example.dpi.controller;

import com.example.dpi.dto.PacketRequest;
import com.example.dpi.dto.PacketResponse;
import com.example.dpi.model.*;
import com.example.dpi.service.PacketProcessor;
import org.springframework.web.bind.annotation.*;

import java.util.concurrent.ExecutionException;

@RestController
@RequestMapping("/dpi")
public class DpiController {

    private final PacketProcessor processor;

    public DpiController(PacketProcessor processor) {
        this.processor = processor;
    }

    // ---------------- Packet Processing ----------------
    @PostMapping("/packet")
    public PacketResponse process(@RequestBody PacketRequest request) throws ExecutionException, InterruptedException {

        FiveTuple tuple = new FiveTuple(
                request.srcIp,
                request.dstIp,
                request.srcPort,
                request.dstPort,
                request.protocol
        );

        byte[] payloadBytes = request.payload != null
                ? request.payload.getBytes()
                : new byte[0];

        // Wait for async processing to complete
        PacketAction action = processor.processPacket(
                tuple,
                payloadBytes,
                payloadBytes.length,
                request.outbound
        ).get();

        Connection conn = processor.getTracker().getOrCreateConnection(tuple);

        PacketResponse response = new PacketResponse();
        response.action = action.name();
        response.appType = conn.getAppType().name();
        response.sni = conn.getSni();
        response.state = conn.getState().name();

        return response;
    }

    // ---------------- Stats Endpoints ----------------
    @GetMapping("/stats/active")
    public int getActiveFlows() {
        return processor.getTracker().getActiveCount();
    }

    @GetMapping("/stats/total-packets")
    public long getTotalPackets() {
        return processor.getTracker().getStats().getTotalPackets();
    }

    @GetMapping("/stats/total-bytes")
    public long getTotalBytes() {
        return processor.getTracker().getStats().getTotalBytes();
    }
}