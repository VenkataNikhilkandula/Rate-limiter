package com.ratelimiter.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserPrincipal implements Serializable {

    /**
     * Policy identifier
     */
    private String policyId;

    /**
     * Policy name
     */
    private String policyName;

    /**
     * Rate limiting algorithm
     *
     * FIXED_WINDOW
     * SLIDING_WINDOW
     * TOKEN_BUCKET
     */
    private String algorithm;

    /**
     * Request limit
     */
    private Long requestLimit;

    /**
     * Window size in seconds
     */
    private Long windowSize;

    /**
     * Token bucket capacity
     */
    private Long bucketCapacity;

    /**
     * Token refill rate
     */
    private Long refillRate;

    /**
     * Whether policy is enabled
     */
    private Boolean enabled;

    /**
     * Human readable description
     */
    private String description;
}