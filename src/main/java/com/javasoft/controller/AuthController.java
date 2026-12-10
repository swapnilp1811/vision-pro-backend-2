package com.javasoft.controller;

import com.javasoft.request.AuthResponse;
import com.javasoft.request.AuthSessionResponse;
import com.javasoft.request.LoginRequest;
import com.javasoft.request.RegisterRequest;
import com.javasoft.service.AuthService;
import jakarta.validation.Valid;
import java.util.Map;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    /**
     * Body: { "name", "email", "password", "role" }
     * Service should hash password with BCryptPasswordEncoder and enforce role/approval rules.
     * Response: { "token", "authorized", "staffUser", "message" }
     */
    @PostMapping("/register")
    public ResponseEntity<AuthResponse> register(@Valid @RequestBody RegisterRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(authService.register(request));
    }

    /**
     * Body: { "email", "password" }
     * Response: { "token", "authorized": true, "staffUser": { id, email, name, role, active } }
     */
    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@Valid @RequestBody LoginRequest request) {
        return ResponseEntity.ok(authService.login(request));
    }

    /**
     * Header: Authorization: Bearer <jwt>
     * Response: { "authorized": true, "staffUser": { id, email, name, role, active } }
     */
    @GetMapping("/me")
    public ResponseEntity<AuthSessionResponse> getCurrentSession(Authentication authentication) {
        return ResponseEntity.ok(authService.getCurrentSession(authentication));
    }

    /**
     * Optional for stateless JWT; invalidates token/session if stateful.
     */
    @PostMapping("/logout")
    public ResponseEntity<Map<String, String>> logout(
            @RequestHeader(value = "Authorization", required = false) String authHeader) {
        authService.logout(authHeader);
        return ResponseEntity.ok(Map.of("status", "signed_out"));
    }
}