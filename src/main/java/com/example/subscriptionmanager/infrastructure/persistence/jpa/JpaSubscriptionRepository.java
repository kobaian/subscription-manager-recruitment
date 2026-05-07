package com.example.subscriptionmanager.infrastructure.persistence.jpa;

import com.example.subscriptionmanager.domain.model.subscription.Subscription;
import com.example.subscriptionmanager.domain.model.subscription.SubscriptionStatus;
import com.example.subscriptionmanager.domain.port.SubscriptionRepository;
import com.example.subscriptionmanager.infrastructure.persistence.mapper.SubscriptionMapper;
import com.example.subscriptionmanager.infrastructure.persistence.springdata.SpringDataSubscriptionRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public class JpaSubscriptionRepository implements SubscriptionRepository {

    private final SpringDataSubscriptionRepository repo;

    public JpaSubscriptionRepository(SpringDataSubscriptionRepository repo) {
        this.repo = repo;
    }

    @Override
    public Optional<Subscription> findActiveByUserId(UUID userId) {
        return repo.findFirstByUserIdAndStatusOrderByStartDateDesc(userId, SubscriptionStatus.ACTIVE.name())
                .map(SubscriptionMapper::toDomain);
    }

    @Override
    public List<Subscription> findByUserId(UUID userId) {
        return repo.findByUserIdOrderByStartDateDesc(userId).stream()
                .map(SubscriptionMapper::toDomain)
                .toList();
    }

    @Override
    public List<Subscription> findActiveWithEndDateBefore(LocalDate today) {
        return repo.findByStatusAndEndDateBefore(SubscriptionStatus.ACTIVE.name(), today).stream()
                .map(SubscriptionMapper::toDomain)
                .toList();
    }

    @Override
    public Subscription save(Subscription subscription) {
        return SubscriptionMapper.toDomain(repo.save(SubscriptionMapper.toEntity(subscription)));
    }

    @Override
    public void saveAll(List<Subscription> subscriptions) {
        repo.saveAll(subscriptions.stream().map(SubscriptionMapper::toEntity).toList());
    }
}