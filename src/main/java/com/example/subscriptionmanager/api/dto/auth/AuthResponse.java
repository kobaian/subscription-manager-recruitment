package com.example.subscriptionmanager.api.dto.auth;

import java.util.UUID;

public record AuthResponse(
        UUID userId,
        String email,
        String role,
        String token
) { }