package com.example.subscriptionmanager.infrastructure.persistence.mapper;

import com.example.subscriptionmanager.domain.model.subscription.Subscription;
import com.example.subscriptionmanager.domain.model.subscription.SubscriptionStatus;
import com.example.subscriptionmanager.infrastructure.persistence.entity.SubscriptionEntity;

import java.time.Instant;

public final class SubscriptionMapper {
    private SubscriptionMapper() { }

    public static Subscription toDomain(SubscriptionEntity e) {
        return new Subscription(
                e.getId(),
                e.getUserId(),
                e.getPlanId(),
                SubscriptionStatus.valueOf(e.getStatus()),
                e.getStartDate(),
                e.getEndDate()
        );
    }

    public static SubscriptionEntity toEntity(Subscription d) {
        return new SubscriptionEntity(
                d.id(),
                d.userId(),
                d.planId(),
                d.status().name(),
                d.startDate(),
                d.endDate()
        );
    }
}