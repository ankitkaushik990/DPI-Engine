package com.example.dpi.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.SetOperations;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import java.util.Set;

@Service
public class RedisService {

    private static final String DOMAIN_KEY = "blocked_domains";

    private final StringRedisTemplate redisTemplate;
    private final SetOperations<String, String> setOps;

    @Autowired
    public RedisService(StringRedisTemplate redisTemplate) {
        this.redisTemplate = redisTemplate;
        this.setOps = redisTemplate.opsForSet();
    }

    // Add domain to Redis
    public void addDomain(String domain) {
        setOps.add(DOMAIN_KEY, domain);
    }

    // Remove domain from Redis
    public void removeDomain(String domain) {
        setOps.remove(DOMAIN_KEY, domain);
    }

    // Get all blocked domains
    public Set<String> getAllDomains() {
        return setOps.members(DOMAIN_KEY);
    }

    // Check if domain is blocked
    public boolean isBlocked(String domain) {
        return setOps.isMember(DOMAIN_KEY, domain);
    }
}