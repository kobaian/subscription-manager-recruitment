package com.example.subscriptionmanager.application.subscription;

import com.example.subscriptionmanager.application.usecase.subscription.ChangePlanUseCase;
import com.example.subscriptionmanager.domain.exception.NotFoundException;
import com.example.subscriptionmanager.domain.model.plan.BillingPeriod;
import com.example.subscriptionmanager.domain.model.plan.Plan;
import com.example.subscriptionmanager.domain.model.plan.PlanName;
import com.example.subscriptionmanager.domain.model.subscription.*;
import com.example.subscriptionmanager.domain.port.*;
import org.junit.jupiter.api.Test;

import java.time.Clock;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

class ChangePlanUseCaseTest {

    @Test
    void shouldExpireCurrentSubscriptionAndCreateNewOneWhenChangingPlan() {
        UUID userId = UUID.randomUUID();
        UUID oldPlanId = UUID.randomUUID();
        UUID newPlanId = UUID.randomUUID();

        var clock = Clock.fixed(Instant.parse("2026-01-01T00:00:00Z"), ZoneOffset.UTC);

        InMemorySubscriptions subs = new InMemorySubscriptions();
        InMemoryPlans plans = new InMemoryPlans();
        InMemoryPayments payments = new InMemoryPayments();

        plans.byId.put(newPlanId, new Plan(newPlanId, PlanName.FREE, 0, BillingPeriod.MONTHLY, 1));

        Subscription active = new Subscription(UUID.randomUUID(), userId, oldPlanId, SubscriptionStatus.ACTIVE,
                LocalDate.of(2025, 12, 1), LocalDate.of(2026, 1, 10));
        subs.activeByUser.put(userId, active);

        ChangePlanUseCase useCase = new ChangePlanUseCase(
                subs, plans, payments,
                runner(),
                clock,
                new SubscriptionPolicy()
        );

        Subscription created = useCase.handle(userId, newPlanId, LocalDate.of(2026, 2, 1));

        assertEquals(SubscriptionStatus.ACTIVE, created.status());
        assertEquals(newPlanId, created.planId());

        Subscription expiredOld = subs.saved.stream()
                .filter(s -> s.id().equals(active.id()))
                .findFirst()
                .orElseThrow();
        assertEquals(SubscriptionStatus.EXPIRED, expiredOld.status());
    }

    @Test
    void shouldThrowWhenUserHasNoActiveSubscription() {
        ChangePlanUseCase useCase = new ChangePlanUseCase(
                new InMemorySubscriptions(), new InMemoryPlans(), new InMemoryPayments(),
                runner(),
                Clock.systemUTC(),
                new SubscriptionPolicy()
        );

        assertThrows(NotFoundException.class,
                () -> useCase.handle(UUID.randomUUID(), UUID.randomUUID(), LocalDate.now().plusDays(30)));
    }

    static class InMemorySubscriptions implements SubscriptionRepository {
        Map<UUID, Subscription> activeByUser = new HashMap<>();
        List<Subscription> saved = new ArrayList<>();

        @Override
        public Optional<Subscription> findActiveByUserId(UUID userId) {
            return Optional.ofNullable(activeByUser.get(userId));
        }

        @Override
        public List<Subscription> findByUserId(UUID userId) {
            return saved.stream().filter(s -> s.userId().equals(userId)).toList();
        }

        @Override
        public List<Subscription> findActiveWithEndDateBefore(LocalDate today) {
            return List.of();
        }

        @Override
        public Subscription save(Subscription subscription) {
            saved.add(subscription);
            if (subscription.status() == SubscriptionStatus.ACTIVE) {
                activeByUser.put(subscription.userId(), subscription);
            } else if (activeByUser.get(subscription.userId()) != null
                    && activeByUser.get(subscription.userId()).id().equals(subscription.id())) {
                activeByUser.remove(subscription.userId());
            }
            return subscription;
        }

        @Override
        public void saveAll(List<Subscription> subscriptions) {
            subscriptions.forEach(this::save);
        }
    }

    static class InMemoryPlans implements PlanRepository {
        Map<UUID, Plan> byId = new HashMap<>();

        @Override
        public List<Plan> findAll() { return new ArrayList<>(byId.values()); }

        @Override
        public Optional<Plan> findById(UUID id) { return Optional.ofNullable(byId.get(id)); }

        @Override
        public Plan save(Plan plan) { byId.put(plan.id(), plan); return plan; }
    }

    static class InMemoryPayments implements PaymentRepository {
        @Override
        public com.example.subscriptionmanager.domain.model.payment.Payment save(com.example.subscriptionmanager.domain.model.payment.Payment payment) {
            return payment;
        }

        @Override
        public List<com.example.subscriptionmanager.domain.model.payment.Payment> findBySubscriptionId(UUID subscriptionId) {
            return List.of();
        }
    }

    private TransactionalRunner runner() {
        return new TransactionalRunner() {
            public <T> T required(SupplierWithException<T> supplier) {
                return supplier.get();
            }};
    }
}