package com.ratelimiter.util;

public final class Constants {

    private Constants() {}

    // =========================
    // RATE LIMITING
    // =========================
    public static final String RATE_LIMIT_PREFIX = "rate_limit:";

    public static final long DEFAULT_WINDOW_SECONDS = 60;

    public static final long DEFAULT_LIMIT = 100;

    // =========================
    // HEADER KEYS
    // =========================
    public static final String HEADER_LIMIT = "X-RateLimit-Limit";

    public static final String HEADER_REMAINING = "X-RateLimit-Remaining";

    public static final String HEADER_RESET = "X-RateLimit-Reset";

    // =========================
    // AUTH HEADERS
    // =========================
    public static final String AUTH_HEADER = "Authorization";

    public static final String API_KEY_HEADER = "X-API-KEY";

    public static final String BEARER_PREFIX = "Bearer ";

    // =========================
    // ROLES
    // =========================
    public static final String ROLE_ADMIN = "ADMIN";

    public static final String ROLE_USER = "USER";
}