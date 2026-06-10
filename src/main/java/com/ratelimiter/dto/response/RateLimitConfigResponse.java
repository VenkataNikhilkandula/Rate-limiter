package com.ratelimiter.dto.response;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class RateLimitConfigResponse {

    private String id;

    private String endpoint;

    private Integer maxRequests;

    private Integer windowSeconds;

    private String clientType;

    private boolean active;
}