package com.example.ratelimiter.model;

import lombok.Getter;

public class TokenBucket {
    private final int capacity;
    @Getter
    private int tokens;
    private final int refillRate;
    private long lastRefillTime;

    public TokenBucket(int capacity, int refillRate) {
        this.capacity = capacity;
        this.refillRate = refillRate;
        this.lastRefillTime = System.currentTimeMillis();
        this.tokens = capacity;
    }

    // synchronized -> ensures thread safety
    public synchronized boolean allowRequest() {
        refill();

        if(tokens > 0) {
            tokens--;
            return true;
        }
        return false;
    }

    private void refill() {
        long now = System.currentTimeMillis();
        long elapsedTime = now - lastRefillTime;

        int tokensToAdd = (int) (elapsedTime / 1000) * refillRate;

        if(tokensToAdd > 0) {
            tokens = Math.min(capacity, tokens + tokensToAdd);
            lastRefillTime = now;
        }
    }
}
