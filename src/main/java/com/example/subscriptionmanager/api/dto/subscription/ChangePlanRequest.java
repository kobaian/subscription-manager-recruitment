package com.example.subscriptionmanager.api.dto.subscription;

import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;
import java.util.UUID;

public record ChangePlanRequest(
        @NotNull UUID newPlanId,
        @NotNull LocalDate newEndDate
) { }