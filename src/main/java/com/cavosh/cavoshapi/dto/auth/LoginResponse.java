package com.cavosh.cavoshapi.dto.auth;

public record LoginResponse(
        Long userId,
        String fullName,
        String email,
        boolean isActive,
        String sessionId
) {}
