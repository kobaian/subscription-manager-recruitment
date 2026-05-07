package com.example.subscriptionmanager.api.controller;

import com.example.subscriptionmanager.api.dto.auth.*;
import com.example.subscriptionmanager.application.dto.AuthResult;
import com.example.subscriptionmanager.application.usecase.auth.LoginUseCase;
import com.example.subscriptionmanager.application.usecase.auth.RegisterUserUseCase;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final RegisterUserUseCase register;
    private final LoginUseCase login;

    public AuthController(RegisterUserUseCase register, LoginUseCase login) {
        this.register = register;
        this.login = login;
    }

    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    public void register(@RequestBody @Valid RegisterRequest req) {
        register.handle(req.email(), req.password());
    }

    @PostMapping("/login")
    public AuthResponse login(@RequestBody @Valid LoginRequest req) {
        AuthResult result = login.handle(req.email(), req.password());
        return new AuthResponse(result.userId(), result.email(), result.role(), result.jwt());
    }
}