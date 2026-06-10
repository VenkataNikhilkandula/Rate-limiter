package com.ratelimiter.repository;

import com.ratelimiter.entity.RateLimitRule;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.List;

@Repository
public interface RateLimitRuleRepository
        extends JpaRepository<RateLimitRule, Long> {

    /**
     * Find rule by API endpoint
     */
    Optional<RateLimitRule> findByEndpoint(String endpoint);

    /**
     * Get all active rules
     */
    List<RateLimitRule> findByActiveTrue();

    /**
     * Check if rule exists for endpoint
     */
    boolean existsByEndpoint(String endpoint);
}