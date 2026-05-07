package com.example.subscriptionmanager.api.dto.payment;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public record PayRequest(
        @NotNull UUID subscriptionId,
        @Min(0) long amountCents,
        boolean succeed
) { }