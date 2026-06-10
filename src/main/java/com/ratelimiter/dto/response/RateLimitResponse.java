package com.ratelimiter.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RateLimitResponse {

    private boolean allowed;

    private Long limit;

    private Long remaining;

    private Long resetTime;

    private Long currentCount;
}