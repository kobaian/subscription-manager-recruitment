package com.example.subscriptionmanager.domain.model.user;

import java.util.UUID;

public record User(
        UUID id,
        String email,
        String passwordHash,
        Role role
) { }