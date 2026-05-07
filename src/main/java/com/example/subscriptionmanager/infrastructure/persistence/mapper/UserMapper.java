package com.example.subscriptionmanager.infrastructure.persistence.mapper;

import com.example.subscriptionmanager.domain.model.user.Role;
import com.example.subscriptionmanager.domain.model.user.User;
import com.example.subscriptionmanager.infrastructure.persistence.entity.UserEntity;

import java.time.Instant;

public final class UserMapper {
    private UserMapper() { }

    public static User toDomain(UserEntity e) {
        return new User(e.getId(), e.getEmail(), e.getPasswordHash(), Role.valueOf(e.getRole()));
    }

    public static UserEntity toEntity(User d) {
        return new UserEntity(d.id(), d.email(), d.passwordHash(), d.role().name());
    }
}