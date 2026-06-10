package com.ratelimiter.util;

public class RedisKeyUtil {

    private RedisKeyUtil() {}

    /**
     * Key format:
     * rate_limit:{clientId}:{endpoint}
     */
    public static String buildRateLimitKey(String clientId, String endpoint) {
        return Constants.RATE_LIMIT_PREFIX
                + clientId
                + ":"
                + sanitize(endpoint);
    }

    /**
     * Replace unsafe characters from endpoint
     */
    private static String sanitize(String endpoint) {
        return endpoint.replace("/", "_");
    }

    /**
     * Example:
     * /api/products → _api_products
     */
}