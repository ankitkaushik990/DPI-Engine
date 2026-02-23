package com.example.dpi.controller;

import com.example.dpi.service.RedisService;
import org.springframework.web.bind.annotation.*;

import java.util.Set;

@RestController
@RequestMapping("/redis")
public class RedisController {

    private final RedisService redisService;

    public RedisController(RedisService redisService) {
        this.redisService = redisService;
    }

    @PostMapping("/block")
    public String blockDomain(@RequestParam String domain) {
        redisService.addDomain(domain);
        return "Domain blocked: " + domain;
    }

    @DeleteMapping("/unblock")
    public String unblockDomain(@RequestParam String domain) {
        redisService.removeDomain(domain);
        return "Domain unblocked: " + domain;
    }

    @GetMapping("/all")
    public Set<String> getAllBlockedDomains() {
        return redisService.getAllDomains();
    }
}