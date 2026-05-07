package com.example.subscriptionmanager.domain.port;

import com.example.subscriptionmanager.domain.model.subscription.Subscription;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface SubscriptionRepository {
    Optional<Subscription> findActiveByUserId(UUID userId);
    List<Subscription> findByUserId(UUID userId);
    List<Subscription> findActiveWithEndDateBefore(LocalDate today);
    Subscription save(Subscription subscription);
    void saveAll(List<Subscription> subscriptions);
}