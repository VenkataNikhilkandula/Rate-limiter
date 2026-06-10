package com.ratelimiter.dto.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RateLimitConfigRequest {

    @NotBlank(message = "Endpoint is required")
    private String endpoint;

    @NotNull(message = "Max requests is required")
    @Min(value = 1, message = "Max requests must be greater than 0")
    private Integer maxRequests;

    @NotNull(message = "Window size is required")
    @Min(value = 1, message = "Window size must be greater than 0")
    private Integer windowSizeSeconds;

    private Boolean active = true;
}