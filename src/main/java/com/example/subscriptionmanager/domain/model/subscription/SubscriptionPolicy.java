package com.example.subscriptionmanager.domain.model.subscription;

import com.example.subscriptionmanager.domain.exception.BusinessRuleViolationException;
import com.example.subscriptionmanager.domain.model.plan.PlanName;

import java.util.Optional;

public final class SubscriptionPolicy {

    public void assertNoActiveSubscription(Optional<Subscription> currentActive) {
        if (currentActive.isPresent()) {
            throw new BusinessRuleViolationException("User can have only one ACTIVE subscription at a time");
        }
    }

    public void assertPaidPlanRequiresPayment(PlanName planName, boolean paymentSuccessful) {
        if (planName == PlanName.FREE) {
            return;
        }
        if (!paymentSuccessful) {
            throw new BusinessRuleViolationException("PRO/ENTERPRISE plans require a successful payment");
        }
    }

    public void assertCancelable(Subscription subscription) {
        if (subscription.status() != SubscriptionStatus.ACTIVE) {
            throw new BusinessRuleViolationException("Only ACTIVE subscriptions can be canceled");
        }
    }
}