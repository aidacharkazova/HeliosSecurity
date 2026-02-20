package com.example.heliussecurity.dto;

import com.example.heliussecurity.entity.User;

import java.time.Instant;
import java.util.List;

public record UserResponse(
        Long id,
        String username,
        List<String> roles,
        boolean enabled,
        Instant createdAt
) {
    public static UserResponse from(User user) {
        return new UserResponse(
                user.getId(),
                user.getUsername(),
                user.getRoles(),
                user.isEnabled(),
                user.getCreatedAt()
        );
    }
}
