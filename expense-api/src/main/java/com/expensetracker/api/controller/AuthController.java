package com.expensetracker.api.controller;

import com.expensetracker.api.request.AuthRequest;
import com.expensetracker.api.security.JwtTokenProvider;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final JwtTokenProvider jwtTokenProvider;

    public AuthController(JwtTokenProvider jwtTokenProvider) {
        this.jwtTokenProvider = jwtTokenProvider;
    }
    @PostMapping("/login")
    public Map<String, String> login(@RequestBody AuthRequest request) {
        String token = jwtTokenProvider.generateToken(request.getUsername());
        return Map.of("token", token);
    }
}
