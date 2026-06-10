package com.ratelimiter.service;

import com.ratelimiter.dto.response.RateLimitResponse;

public interface RateLimitService {

    /**
     * Validate request for rate limiting
     *
     * @param clientId userId / apiKey
     * @param endpoint API path
     */
    RateLimitResponse validateRequest(String clientId, String endpoint);
}