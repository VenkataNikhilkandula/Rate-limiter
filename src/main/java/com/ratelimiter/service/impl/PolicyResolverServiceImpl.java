package com.ratelimiter.service.impl;

import com.ratelimiter.entity.RateLimitRule;
import com.ratelimiter.repository.RateLimitRuleRepository;
import com.ratelimiter.service.PolicyResolverService;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PolicyResolverServiceImpl implements PolicyResolverService {

    private final RateLimitRuleRepository ruleRepository;

    @Override
    public RateLimitRule getRule(String endpoint) {

        return ruleRepository.findByEndpoint(endpoint)
                .orElseThrow();
    }
}