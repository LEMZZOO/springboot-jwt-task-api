package com.lamin.taskapi.dto.auth;

public record AuthResponse(
        String token,
        String tokenType
) {}