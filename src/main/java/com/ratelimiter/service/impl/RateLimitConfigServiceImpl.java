package com.ratelimiter.service.impl;

import com.ratelimiter.dto.request.RateLimitConfigRequest;
import com.ratelimiter.entity.RateLimitRule;
import com.ratelimiter.exception.ResourceNotFoundException;
import com.ratelimiter.repository.RateLimitRuleRepository;
import com.ratelimiter.service.RateLimitConfigService;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RateLimitConfigServiceImpl implements RateLimitConfigService {

    private final RateLimitRuleRepository repository;

    @Override
    public RateLimitRule createRule(RateLimitConfigRequest request) {

        RateLimitRule rule = new RateLimitRule();

        rule.setEndpoint(request.getEndpoint());
        rule.setMaxRequests(request.getMaxRequests());
        rule.setWindowSizeSeconds(request.getWindowSizeSeconds());
        rule.setActive(request.getActive() != null ? request.getActive() : true);

        return repository.save(rule);
    }

    @Override
    public List<RateLimitRule> getAllRules() {
        return repository.findAll();
    }

    @Override
    public RateLimitRule getRuleById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Rule not found with id: " + id));
    }

    @Override
    public RateLimitRule updateRule(Long id, RateLimitConfigRequest request) {
        RateLimitRule rule = getRuleById(id);

        rule.setEndpoint(request.getEndpoint());
        rule.setMaxRequests(request.getMaxRequests());
        rule.setWindowSizeSeconds(request.getWindowSizeSeconds());
        rule.setActive(request.getActive());

        return repository.save(rule);
    }

    @Override
    public void deleteRule(Long id) {
        // FIXED: Added verification safety check to prevent silent DB delete failures
        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException("Rule not found with id: " + id);
        }
        repository.deleteById(id);
    }
}
