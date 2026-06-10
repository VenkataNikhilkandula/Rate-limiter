package com.ratelimiter.interceptor;

import com.ratelimiter.dto.response.RateLimitResponse;
import com.ratelimiter.service.RateLimitService;
import com.ratelimiter.util.HeaderUtil;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
@RequiredArgsConstructor
public class RateLimitInterceptor implements HandlerInterceptor {

    private final RateLimitService rateLimitService;

    @Override
    public boolean preHandle(
            HttpServletRequest request,
            HttpServletResponse response,
            Object handler) throws Exception {

        String endpoint = request.getRequestURI();
        String clientId = resolveClientId();

        // Skip public/system endpoints
        if (isExcluded(endpoint)) {
            return true;
        }

        try {
            RateLimitResponse result =
                    rateLimitService.validateRequest(clientId, endpoint);

            // Attach headers for observability
            HeaderUtil.addRateLimitHeaders(response, result);

            return true;

        } catch (Exception ex) {

            // Block request if rate limit exceeded
            response.setStatus(429);
            response.setContentType("application/json");

            response.getWriter().write("""
                    {
                      "success": false,
                      "message": "Too Many Requests - Rate limit exceeded",
                      "status": 429
                    }
                    """);

            return false;
        }
    }

    /**
     * Extract authenticated client identity
     */
    private String resolveClientId() {

        Authentication auth =
                SecurityContextHolder.getContext().getAuthentication();

        if (auth == null || !auth.isAuthenticated()) {
            return "anonymous";
        }

        return auth.getName();
    }

    /**
     * Exclude non-protected endpoints
     */
    private boolean isExcluded(String endpoint) {

        return endpoint.startsWith("/swagger-ui")
                || endpoint.startsWith("/v3/api-docs")
                || endpoint.startsWith("/actuator")
                || endpoint.startsWith("/auth")
                || endpoint.startsWith("/rate-limit/config");
    }
}