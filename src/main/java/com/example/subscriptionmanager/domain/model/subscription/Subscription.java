package com.example.subscriptionmanager.domain.model.subscription;

import java.time.LocalDate;
import java.util.UUID;

public record Subscription(
        UUID id,
        UUID userId,
        UUID planId,
        SubscriptionStatus status,
        LocalDate startDate,
        LocalDate endDate
) {
    public Subscription withStatus(SubscriptionStatus newStatus) {
        return new Subscription(id, userId, planId, newStatus, startDate, endDate);
    }

    public Subscription withEndDate(LocalDate newEndDate) {
        return new Subscription(id, userId, planId, status, startDate, newEndDate);
    }

    public Subscription expireIfEnded(LocalDate today) {
        if (status != SubscriptionStatus.ACTIVE) return this;
        if (!endDate.isBefore(today)) return this;

        return withStatus(SubscriptionStatus.EXPIRED);
    }
}