package com.example.ratelimiter.model;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class RateLimitRequest {
    private String userId;
    private String api;

}
