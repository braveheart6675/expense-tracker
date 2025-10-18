package com.expensetracker.api.controller;

import com.expensetracker.api.request.AuthRequest;
import com.expensetracker.api.request.RegisterRequest;
import com.expensetracker.api.security.JwtTokenProvider;
import com.expensetracker.service.core.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@Tag(
        name = "Authentication",
        description = "Endpoints for user registration and login (JWT-based authentication)"
)
@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final JwtTokenProvider jwtTokenProvider;
    private final UserService userService;

    public AuthController(
            AuthenticationManager authenticationManager,
            JwtTokenProvider jwtTokenProvider,
            UserService userService
    ) {
        this.authenticationManager = authenticationManager;
        this.jwtTokenProvider = jwtTokenProvider;
        this.userService = userService;
    }

    @Operation(
            summary = "Register a new user",
            description = "Creates a new user account with username and password.",
            responses = {
                    @ApiResponse(responseCode = "200", description = "User registered successfully"),
                    @ApiResponse(responseCode = "400", description = "Invalid input", content = @Content),
                    @ApiResponse(responseCode = "409", description = "User already exists", content = @Content)
            }
    )
    @PostMapping("/register")
    public String register(
            @Parameter(description = "Registration request containing username and password", required = true)
            @RequestBody RegisterRequest request
    ) {
        userService.register(request.getUsername(), request.getPassword());
        return "User registered successfully";
    }

    @Operation(
            summary = "Login and get JWT token",
            description = "Authenticates the user and returns a JWT token for accessing protected endpoints.",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Login successful, JWT token returned",
                            content = @Content(mediaType = "application/json",
                                    schema = @Schema(example = "{\"token\": \"<JWT_TOKEN_HERE>\"}"))),
                    @ApiResponse(responseCode = "401", description = "Invalid credentials", content = @Content)
            }
    )
    @PostMapping("/login")
    public Map<String, String> login(
            @Parameter(description = "Authentication request containing username and password", required = true)
            @RequestBody AuthRequest request
    ) {
        Authentication auth = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getUsername(), request.getPassword()
                )
        );
        String token = jwtTokenProvider.generateToken(auth.getName());
        return Map.of("token", token);
    }
}
