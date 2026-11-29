package com.travelplan.user_service.dto;

import java.time.LocalDateTime;

public record UserResponse(
    Long id,
    String firstName,
    String lastName,
    String email,
    String phone,
    String role,
    LocalDateTime createdAt
) {}
