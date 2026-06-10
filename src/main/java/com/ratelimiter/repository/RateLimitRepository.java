package com.ratelimiter.repository;

public interface RateLimitRepository {

    /**
     * Increment request count for a key
     * Example key:
     * rate_limit:user123:/api/products
     */
    Long increment(String key);

    /**
     * Set expiry for rate limit window
     */
    void setExpiry(String key, long ttlInSeconds);

    /**
     * Get current request count
     */
    Long getCount(String key);

    /**
     * Get remaining TTL for key
     */
    Long getTtl(String key);

    /**
     * Reset counter manually (optional admin use)
     */
    void reset(String key);
}