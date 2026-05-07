package com.example.subscriptionmanager.application.usecase.subscription;

import com.example.subscriptionmanager.domain.model.subscription.Subscription;
import com.example.subscriptionmanager.domain.port.SubscriptionRepository;

import java.util.List;
import java.util.UUID;

public class GetMySubscriptionsUseCase {

    private final SubscriptionRepository subscriptionRepository;

    public GetMySubscriptionsUseCase(SubscriptionRepository subscriptionRepository) {
        this.subscriptionRepository = subscriptionRepository;
    }

    public List<Subscription> handle(UUID userId) {
        return subscriptionRepository.findByUserId(userId);
    }
}