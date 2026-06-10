package com.ratelimiter.controller;

import com.ratelimiter.dto.request.RateLimitConfigRequest;
import com.ratelimiter.dto.response.ApiResponse;
import com.ratelimiter.entity.RateLimitRule;
import com.ratelimiter.service.RateLimitConfigService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/rate-limit/config")
@RequiredArgsConstructor
public class RateLimitConfigController {

    private final RateLimitConfigService rateLimitConfigService;

    @PostMapping
    public ResponseEntity<ApiResponse<RateLimitRule>>
    createRule(
            @Valid @RequestBody
            RateLimitConfigRequest request) {

        RateLimitRule rule =
                rateLimitConfigService.createRule(request);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(
                        new ApiResponse<>(
                                true,
                                "Rate limit rule created successfully",
                                rule
                        )
                );
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<RateLimitRule>>>
    getAllRules() {

        return ResponseEntity.ok(
                new ApiResponse<>(
                        true,
                        "Rules fetched successfully",
                        rateLimitConfigService.getAllRules()
                )
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<RateLimitRule>>
    getRuleById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                new ApiResponse<>(
                        true,
                        "Rule fetched successfully",
                        rateLimitConfigService.getRuleById(id)
                )
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<RateLimitRule>>
    updateRule(
            @PathVariable Long id,
            @Valid @RequestBody
            RateLimitConfigRequest request) {

        RateLimitRule rule =
                rateLimitConfigService.updateRule(id, request);

        return ResponseEntity.ok(
                new ApiResponse<>(
                        true,
                        "Rule updated successfully",
                        rule
                )
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<String>>
    deleteRule(
            @PathVariable Long id) {

        rateLimitConfigService.deleteRule(id);

        return ResponseEntity.ok(
                new ApiResponse<>(
                        true,
                        "Rule deleted successfully",
                        null
                )
        );
    }
}