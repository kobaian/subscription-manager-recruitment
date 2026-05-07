package com.example.subscriptionmanager.application.usecase.subscription;

import com.example.subscriptionmanager.domain.exception.NotFoundException;
import com.example.subscriptionmanager.domain.model.subscription.Subscription;
import com.example.subscriptionmanager.domain.model.subscription.SubscriptionPolicy;
import com.example.subscriptionmanager.domain.model.subscription.SubscriptionStatus;
import com.example.subscriptionmanager.domain.port.SubscriptionRepository;
import com.example.subscriptionmanager.domain.port.TransactionalRunner;

import java.util.UUID;

public class CancelSubscriptionUseCase {

    private final SubscriptionRepository subscriptionRepository;
    private final TransactionalRunner tx;
    private final SubscriptionPolicy policy;

    public CancelSubscriptionUseCase(SubscriptionRepository subscriptionRepository, TransactionalRunner tx, SubscriptionPolicy policy) {
        this.subscriptionRepository = subscriptionRepository;
        this.tx = tx;
        this.policy = policy;
    }

    public Subscription handle(UUID userId) {
        return tx.required(() -> {
            Subscription active = subscriptionRepository.findActiveByUserId(userId)
                    .orElseThrow(() -> new NotFoundException("No ACTIVE subscription found"));
            policy.assertCancelable(active);
            return subscriptionRepository.save(active.withStatus(SubscriptionStatus.CANCELED));
        });
    }
}