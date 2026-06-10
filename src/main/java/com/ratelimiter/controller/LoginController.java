package com.ratelimiter.controller;

import com.ratelimiter.dto.request.LoginRequest;
import com.ratelimiter.dto.response.AuthResponse;
import com.ratelimiter.security.JwtTokenProvider;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class LoginController {

    private final JwtTokenProvider jwtTokenProvider;

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody LoginRequest request) {

        // ⚠️ Simple demo authentication (replace with DB in real project)
        if (!isValidUser(request.getUsername(), request.getPassword())) {
            return ResponseEntity.status(401).build();
        }

        String token = jwtTokenProvider.generateToken(request.getUsername());

        AuthResponse response = new AuthResponse();
        response.setToken(token);
        response.setUsername(request.getUsername());
        response.setMessage("Login successful");

        return ResponseEntity.ok(response);
    }

    // Dummy authentication (replace with UserService + DB later)
    private boolean isValidUser(String username, String password) {
        return "admin".equals(username) && "admin123".equals(password);
    }
}