package com.example.ratelimiter.controller;

import com.example.ratelimiter.model.RateLimitRequest;
import com.example.ratelimiter.model.RateLimitResponse;
import com.example.ratelimiter.service.RateLimiterService;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/rate-limit")
public class RateLimiterController {

    private RateLimiterService rateLimiterService;

    public RateLimiterController(RateLimiterService rateLimiterService) {
        this.rateLimiterService = rateLimiterService;
    }

    @PostMapping("/check")
    public RateLimitResponse check(@RequestBody RateLimitRequest request) {

        String key = request.getUserId() + ":" + request.getApi();

        boolean allowed = rateLimiterService.allowRequest(key);
        int remaining = rateLimiterService.getRemainingTokens(key);

        return new RateLimitResponse(allowed, remaining);
    }
}
