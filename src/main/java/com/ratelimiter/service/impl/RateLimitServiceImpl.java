package com.ratelimiter.service.impl; // FIXED: Aligned implementation into the .impl subpackage

import com.ratelimiter.dto.response.RateLimitResponse;
import com.ratelimiter.entity.RateLimitRule;
import com.ratelimiter.exception.RateLimitExceededException; // FIXED: Added missing exception import
import com.ratelimiter.repository.RateLimitRepository;
import com.ratelimiter.service.RateLimitService; // FIXED: Valid now that this file lives in .impl
import com.ratelimiter.service.PolicyResolverService; // FIXED: Added missing dependency service import

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Instant;

@Service
@RequiredArgsConstructor
public class RateLimitServiceImpl implements RateLimitService {

    private final RateLimitRepository rateLimitRepository;
    private final PolicyResolverService policyResolverService;

    @Override
    public RateLimitResponse validateRequest(String clientId, String endpoint) {

        RateLimitRule rule = policyResolverService.getRule(endpoint);

        String key = buildKey(clientId, endpoint);

        Long currentCount = rateLimitRepository.increment(key);

        // First request → set expire window
        if (currentCount == 1) {
            rateLimitRepository.setExpiry(key, rule.getWindowSizeSeconds());
        }

        // FIXED: Explicitly handle primitive conversion to prevent unexpected NullPointerExceptions
        long maxRequests = rule.getMaxRequests() != null ? rule.getMaxRequests().longValue() : 0L;
        long remaining = maxRequests - currentCount;
        long ttl = rateLimitRepository.getTtl(key);

        boolean allowed = currentCount <= maxRequests;

        if (!allowed) {
            throw new RateLimitExceededException(
                    "Too many requests. Limit = " + maxRequests
            );
        }

        return RateLimitResponse.builder()
                .allowed(true)
                .limit(maxRequests)
                .remaining(Math.max(remaining, 0))
                .currentCount(currentCount)
                .resetTime(Instant.now().getEpochSecond() + ttl)
                .build();
    }

    private String buildKey(String clientId, String endpoint) {
        return "rate_limit:" + clientId + ":" + endpoint;
    }
}
