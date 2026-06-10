package com.ratelimiter.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RateLimitRequest {

    /**
     * User ID extracted from JWT or Security Context
     */
    @NotBlank(message = "User ID is required")
    private String userId;

    /**
     * API Key if API key authentication is used
     */
    private String apiKey;

    /**
     * Endpoint being accessed
     * Example: /api/products
     */
    @NotBlank(message = "Endpoint is required")
    private String endpoint;

    /**
     * HTTP Method
     * GET, POST, PUT, DELETE
     */
    @NotBlank(message = "HTTP Method is required")
    private String httpMethod;

    /**
     * Client Type
     * USER
     * PREMIUM
     * ADMIN
     * API_KEY
     */
    private String clientType;

    /**
     * Request timestamp
     */
    private long requestTimestamp;
}