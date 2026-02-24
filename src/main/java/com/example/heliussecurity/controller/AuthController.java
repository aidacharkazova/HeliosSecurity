package com.example.heliussecurity.controller;

import com.example.heliussecurity.dto.LoginRequest;
import com.example.heliussecurity.dto.LoginResponse;
import com.example.heliussecurity.dto.RefreshRequest;
import com.example.heliussecurity.dto.RegisterRequest;
import com.example.heliussecurity.dto.UserResponse;
import com.example.heliussecurity.entity.User;
import com.example.heliussecurity.service.JwtService;
import com.example.heliussecurity.service.RefreshTokenService;
import com.example.heliussecurity.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final UserService userService;
    private final JwtService jwtService;
    private final RefreshTokenService refreshTokenService;

    public AuthController(UserService userService, JwtService jwtService, RefreshTokenService refreshTokenService) {
        this.userService = userService;
        this.jwtService = jwtService;
        this.refreshTokenService = refreshTokenService;
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@Valid @RequestBody LoginRequest request) {
        UserResponse userResponse = userService.login(request);
        User user = (User) userService.loadUserByUsername(userResponse.username());
        String accessToken = jwtService.generateToken(user);
        String refreshToken = refreshTokenService.createRefreshToken(user);
        return ResponseEntity.ok(LoginResponse.of(accessToken, refreshToken, userResponse));
    }

    @PostMapping("/refresh")
    public ResponseEntity<LoginResponse> refresh(@Valid @RequestBody RefreshRequest request) {
        User user = refreshTokenService.validateAndGetUser(request.refreshToken());
        refreshTokenService.revoke(request.refreshToken());
        String accessToken = jwtService.generateToken(user);
        String newRefreshToken = refreshTokenService.createRefreshToken(user);
        return ResponseEntity.ok(LoginResponse.of(accessToken, newRefreshToken, UserResponse.from(user)));
    }

    @PostMapping("/register")
    public ResponseEntity<UserResponse> register(@Valid @RequestBody RegisterRequest request) {
        UserResponse user = userService.register(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(user);
    }
}
