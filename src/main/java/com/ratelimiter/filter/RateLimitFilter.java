package com.ratelimiter.filter;

import com.ratelimiter.dto.response.RateLimitResponse;
import com.ratelimiter.entity.UserPrincipal;
import com.ratelimiter.security.UserDetailsImpl;
import com.ratelimiter.service.RateLimitService;
import com.ratelimiter.util.HeaderUtil;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
@RequiredArgsConstructor
public class RateLimitFilter extends OncePerRequestFilter {

    private final RateLimitService rateLimitService;

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain)
            throws ServletException, IOException {

        String endpoint = request.getRequestURI();

        String clientId = resolveClientId();

        // Skip rate limiting for internal or public endpoints
        if (isExcluded(endpoint)) {
            filterChain.doFilter(request, response);
            return;
        }

        try {
            RateLimitResponse rateLimitResponse =
                    rateLimitService.validateRequest(clientId, endpoint);

            // Add rate limit headers
            HeaderUtil.addRateLimitHeaders(
                    response,
                    rateLimitResponse
            );

            filterChain.doFilter(request, response);

        } catch (Exception ex) {

            // Handle Rate Limit Exceeded
            response.setStatus(429);
            response.setContentType("application/json");

            String json = """
                    {
                      "success": false,
                      "message": "Too Many Requests - Rate limit exceeded",
                      "status": 429
                    }
                    """;

            response.getWriter().write(json);
        }
    }

    /**
     * Extract client identity from SecurityContext
     * Supports:
     * - JWT username
     * - API Key user
     */
    private String resolveClientId() {

        Authentication auth =
                SecurityContextHolder.getContext().getAuthentication();

        if (auth == null || !auth.isAuthenticated()) {
            return "anonymous";
        }

        Object principal = auth.getPrincipal();

        if (principal instanceof UserDetailsImpl user) {
            return user.getUsername();
        }

        return auth.getName();
    }

    /**
     * Exclude public or system endpoints
     */
    private boolean isExcluded(String endpoint) {

        return endpoint.startsWith("/swagger-ui")
                || endpoint.startsWith("/v3/api-docs")
                || endpoint.startsWith("/actuator")
                || endpoint.startsWith("/auth");
    }
}