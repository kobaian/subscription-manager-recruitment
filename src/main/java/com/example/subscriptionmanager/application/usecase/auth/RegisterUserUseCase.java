package com.example.subscriptionmanager.application.usecase.auth;

import com.example.subscriptionmanager.domain.exception.BusinessRuleViolationException;
import com.example.subscriptionmanager.domain.model.user.PasswordHasher;
import com.example.subscriptionmanager.domain.model.user.Role;
import com.example.subscriptionmanager.domain.model.user.User;
import com.example.subscriptionmanager.domain.port.TransactionalRunner;
import com.example.subscriptionmanager.domain.port.UserRepository;

import java.util.UUID;

public class RegisterUserUseCase {

    private final UserRepository userRepository;
    private final PasswordHasher passwordHasher;
    private final TransactionalRunner tx;

    public RegisterUserUseCase(UserRepository userRepository, PasswordHasher passwordHasher, TransactionalRunner tx) {
        this.userRepository = userRepository;
        this.passwordHasher = passwordHasher;
        this.tx = tx;
    }

    public User handle(String email, String rawPassword) {
        return tx.required(() -> {
            if (userRepository.existsByEmail(email)) {
                throw new BusinessRuleViolationException("Email is already registered");
            }
            User user = new User(
                    UUID.randomUUID(),
                    email.toLowerCase(),
                    passwordHasher.hash(rawPassword),
                    Role.USER
            );
            return userRepository.save(user);
        });
    }
}