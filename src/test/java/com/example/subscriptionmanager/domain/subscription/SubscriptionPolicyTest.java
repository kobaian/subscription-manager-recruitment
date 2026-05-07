package com.example.subscriptionmanager.domain.subscription;

import com.example.subscriptionmanager.domain.exception.BusinessRuleViolationException;
import com.example.subscriptionmanager.domain.model.plan.PlanName;
import com.example.subscriptionmanager.domain.model.subscription.SubscriptionPolicy;
import com.example.subscriptionmanager.domain.model.subscription.Subscription;
import com.example.subscriptionmanager.domain.model.subscription.SubscriptionStatus;
import org.junit.jupiter.api.Test;

import java.util.*;
import java.time.*;
import static org.junit.jupiter.api.Assertions.*;

class SubscriptionPolicyTest {

    private final SubscriptionPolicy policy = new SubscriptionPolicy();

    @Test
    void shouldRequirePaymentForPaidPlan() {
        assertThrows(BusinessRuleViolationException.class,
                () -> policy.assertPaidPlanRequiresPayment(PlanName.PRO, false));

        assertDoesNotThrow(() -> policy.assertPaidPlanRequiresPayment(PlanName.ENTERPRISE, true));
    }

    @Test
    void shouldAllowFreePlanWithoutPayment() {
        assertDoesNotThrow(() -> policy.assertPaidPlanRequiresPayment(PlanName.FREE, false));
    }

    @Test
    void shouldRejectWhenActiveSubscriptionExists() {
        Optional<Subscription> subscription = Optional.of(new Subscription(
                UUID.randomUUID(),
                UUID.randomUUID(),
                UUID.randomUUID(),
                SubscriptionStatus.ACTIVE,
                LocalDate.now(),
                LocalDate.now().plusDays(1)
        ));

        assertThrows(BusinessRuleViolationException.class,
                () -> policy.assertNoActiveSubscription(subscription));
    }

    @Test
    void shouldAllowCancellingActiveSubscription() {
        Subscription subscription = new Subscription(
                UUID.randomUUID(),
                UUID.randomUUID(),
                UUID.randomUUID(),
                SubscriptionStatus.ACTIVE,
                LocalDate.now(),
                LocalDate.now().plusDays(1)
        );

        assertDoesNotThrow(() ->
                policy.assertCancelable(subscription));
    }

    @Test
    void shouldRejectCancellingNonActiveSubscription() {
        Subscription subscription = new Subscription(
                UUID.randomUUID(),
                UUID.randomUUID(),
                UUID.randomUUID(),
                SubscriptionStatus.CANCELED,
                LocalDate.now(),
                LocalDate.now().plusDays(1)
        );

        assertThrows(BusinessRuleViolationException.class,
                () -> policy.assertCancelable(subscription));
    }
}