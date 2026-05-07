package com.example.subscriptionmanager.application.usecase.subscription;

import com.example.subscriptionmanager.domain.exception.NotFoundException;
import com.example.subscriptionmanager.domain.model.plan.Plan;
import com.example.subscriptionmanager.domain.model.subscription.Subscription;
import com.example.subscriptionmanager.domain.model.subscription.SubscriptionPolicy;
import com.example.subscriptionmanager.domain.model.subscription.SubscriptionStatus;
import com.example.subscriptionmanager.domain.port.*;

import java.time.Clock;
import java.time.LocalDate;
import java.util.UUID;

public class ChangePlanUseCase {

    private final SubscriptionRepository subscriptionRepository;
    private final PlanRepository planRepository;
    private final PaymentRepository paymentRepository;
    private final TransactionalRunner tx;
    private final Clock clock;
    private final SubscriptionPolicy policy;

    public ChangePlanUseCase(
            SubscriptionRepository subscriptionRepository,
            PlanRepository planRepository,
            PaymentRepository paymentRepository,
            TransactionalRunner tx,
            Clock clock,
            SubscriptionPolicy policy
    ) {
        this.subscriptionRepository = subscriptionRepository;
        this.planRepository = planRepository;
        this.paymentRepository = paymentRepository;
        this.tx = tx;
        this.clock = clock;
        this.policy = policy;
    }

    public Subscription handle(UUID userId, UUID newPlanId, LocalDate newEndDate) {
        return tx.required(() -> {
            Subscription active = subscriptionRepository.findActiveByUserId(userId)
                    .orElseThrow(() -> new NotFoundException("No ACTIVE subscription found"));

            Plan plan = planRepository.findById(newPlanId)
                    .orElseThrow(() -> new NotFoundException("Plan not found: " + newPlanId));

            var today = LocalDate.now(clock);

            subscriptionRepository.save(active.withStatus(SubscriptionStatus.EXPIRED).withEndDate(today));

            Subscription created = subscriptionRepository.save(new Subscription(
                    UUID.randomUUID(),
                    userId,
                    plan.id(),
                    SubscriptionStatus.ACTIVE,
                    today,
                    newEndDate
            ));

            boolean paymentSuccess = plan.name().isFree() || CreateSubscriptionUseCase.MockPaymentLogic.shouldSucceed();
            policy.assertPaidPlanRequiresPayment(plan.name(), paymentSuccess);

            if (!plan.name().isFree()) {
                paymentRepository.save(CreateSubscriptionUseCase.MockPaymentLogic.successPaymentFor(created.id(), plan.priceCents()));
            }

            return created;
        });
    }
}