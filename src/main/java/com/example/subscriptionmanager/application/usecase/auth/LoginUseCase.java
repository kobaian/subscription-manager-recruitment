package com.example.subscriptionmanager.application.usecase.auth;

import com.example.subscriptionmanager.application.dto.AuthResult;
import com.example.subscriptionmanager.domain.exception.BusinessRuleViolationException;
import com.example.subscriptionmanager.domain.model.user.User;
import com.example.subscriptionmanager.domain.port.UserRepository;
import com.example.subscriptionmanager.infrastructure.security.JwtService;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;

public class LoginUseCase {

    private final AuthenticationManager authenticationManager;
    private final UserRepository userRepository;
    private final JwtService jwtService;

    public LoginUseCase(AuthenticationManager authenticationManager, UserRepository userRepository, JwtService jwtService) {
        this.authenticationManager = authenticationManager;
        this.userRepository = userRepository;
        this.jwtService = jwtService;
    }

    public AuthResult handle(String email, String password) {
        authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(email, password));

        User user = userRepository.findByEmail(email.toLowerCase())
                .orElseThrow(() -> new BusinessRuleViolationException("Invalid credentials"));

        String token = jwtService.generate(user.id(), user.email(), user.role().name());
        return new AuthResult(user.id(), user.email(), user.role().name(), token);
    }
}