package com.ratelimiter.util;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZoneOffset;

public class DateTimeUtil {

    private DateTimeUtil() {}

    /**
     * Get current epoch seconds
     */
    public static long currentEpochSeconds() {
        return Instant.now().getEpochSecond();
    }

    /**
     * Convert TTL (seconds) to reset timestamp
     */
    public static long calculateResetTime(long ttlSeconds) {
        return currentEpochSeconds() + ttlSeconds;
    }

    /**
     * Convert epoch seconds to LocalDateTime
     */
    public static LocalDateTime toLocalDateTime(long epochSeconds) {
        return LocalDateTime.ofInstant(
                Instant.ofEpochSecond(epochSeconds),
                ZoneId.systemDefault()
        );
    }

    /**
     * Get UTC time
     */
    public static LocalDateTime nowUTC() {
        return LocalDateTime.now(ZoneOffset.UTC);
    }
}