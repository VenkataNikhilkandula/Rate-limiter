package com.ratelimiter.service;

import com.ratelimiter.entity.RateLimitRule;

public interface PolicyResolverService {

    /**
     * Get rate limit rule for endpoint
     */
    RateLimitRule getRule(String endpoint);
}