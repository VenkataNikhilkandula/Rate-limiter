package com.ratelimiter.util;

import com.ratelimiter.dto.response.RateLimitResponse;
import jakarta.servlet.http.HttpServletResponse;

public class HeaderUtil {

    private HeaderUtil() {}

    public static void addRateLimitHeaders(
            HttpServletResponse response,
            RateLimitResponse rateLimit) {

        response.setHeader(
                Constants.HEADER_LIMIT,
                String.valueOf(rateLimit.getLimit())
        );

        response.setHeader(
                Constants.HEADER_REMAINING,
                String.valueOf(rateLimit.getRemaining())
        );

        response.setHeader(
                Constants.HEADER_RESET,
                String.valueOf(rateLimit.getResetTime())
        );
    }
}