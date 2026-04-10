package com.example.ratelimiter.controller;

import com.example.ratelimiter.model.RateLimitRequest;
import com.example.ratelimiter.model.RateLimitResponse;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/rate-limit")
public class RateLimiterController {
    @PostMapping("/check")
    public RateLimitResponse check(@RequestBody RateLimitRequest request) {
        // for now always allow
        return new RateLimitResponse(true, 100);
    }
}
