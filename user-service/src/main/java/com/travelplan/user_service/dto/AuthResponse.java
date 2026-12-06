package com.travelplan.user_service.dto;

public record AuthResponse(
    String token,
    String tokenType,
    Long userId,
    String email,
    String role
) {}