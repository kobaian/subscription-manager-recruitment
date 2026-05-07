package com.example.subscriptionmanager.application.dto;

import java.util.UUID;

public record AuthResult(
        UUID userId,
        String email,
        String role,
        String jwt
) { }