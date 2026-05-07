package com.example.subscriptionmanager.api.dto.subscription;

import com.example.subscriptionmanager.domain.model.subscription.SubscriptionStatus;

import java.time.LocalDate;
import java.util.UUID;

public record SubscriptionResponse(
        UUID id,
        UUID userId,
        UUID planId,
        SubscriptionStatus status,
        LocalDate startDate,
        LocalDate endDate
) { }