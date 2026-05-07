package com.example.subscriptionmanager.domain.model.user;

public interface PasswordHasher {
    String hash(String rawPassword);
}