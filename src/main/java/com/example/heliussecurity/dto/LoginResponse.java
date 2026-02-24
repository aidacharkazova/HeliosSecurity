package com.example.heliussecurity.dto;

public record LoginResponse(
        String token,
        String type,
        String refreshToken,
        UserResponse user
) {
    public static LoginResponse of(String token, String refreshToken, UserResponse user) {
        return new LoginResponse(token, "Bearer", refreshToken, user);
    }
}
