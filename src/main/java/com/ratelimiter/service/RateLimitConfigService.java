package com.ratelimiter.service;

import com.ratelimiter.dto.request.RateLimitConfigRequest;
import com.ratelimiter.entity.RateLimitRule;

import java.util.List;

public interface RateLimitConfigService {

    RateLimitRule createRule(RateLimitConfigRequest request);

    List<RateLimitRule> getAllRules();

    RateLimitRule getRuleById(Long id);

    RateLimitRule updateRule(Long id, RateLimitConfigRequest request);

    void deleteRule(Long id);
}