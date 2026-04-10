package com.example.ratelimiter.model;

import lombok.Getter;

@Getter
public class RateLimitResponse {
    private final boolean allowed;
    private final int remainingTokens;

    public RateLimitResponse(boolean allowed, int remainingTokens) {
        this.allowed = allowed;
        this.remainingTokens = remainingTokens;
    }

}
