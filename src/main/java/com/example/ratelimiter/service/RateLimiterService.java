package com.example.ratelimiter.service;

import com.example.ratelimiter.model.TokenBucket;
import org.springframework.stereotype.Service;

import java.util.concurrent.ConcurrentHashMap;

@Service
public class RateLimiterService {
    private final ConcurrentHashMap<String, TokenBucket> bucketMap = new ConcurrentHashMap<>();

    private TokenBucket getBucket(String key) {
        // create bucket if not exist
        return bucketMap.computeIfAbsent(key, k->new TokenBucket(5,1));
    }

    public boolean allowRequest(String key) {
        return getBucket(key).allowRequest();
    }

    public int getRemainingTokens(String key) {
        return getBucket(key).getTokens();
    }
}
