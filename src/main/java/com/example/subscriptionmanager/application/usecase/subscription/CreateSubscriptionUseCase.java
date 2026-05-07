package com.example.subscriptionmanager.application.usecase.subscription;

import com.example.subscriptionmanager.domain.exception.NotFoundException;
import com.example.subscriptionmanager.domain.model.plan.Plan;
import com.example.subscriptionmanager.domain.model.subscription.Subscription;
import com.example.subscriptionmanager.domain.model.subscription.SubscriptionPolicy;
import com.example.subscriptionmanager.domain.model.subscription.SubscriptionStatus;
import com.example.subscriptionmanager.domain.model.payment.Payment;
import com.example.subscriptionmanager.domain.model.payment.PaymentStatus;
import com.example.subscriptionmanager.domain.port.*;

import java.time.Clock;
import java.time.LocalDate;
import java.util.UUID;

public class CreateSubscriptionUseCase {

    private final SubscriptionRepository subscriptionRepository;
    private final PlanRepository planRepository;
    private final PaymentRepository paymentRepository;
    private final TransactionalRunner tx;
    private final Clock clock;
    private final SubscriptionPolicy policy;

    public CreateSubscriptionUseCase(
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

    /**
     * For paid plans we generate a mock successful payment in the same transaction
     * (keeps the domain rule: paid plans require successful payment).
     */
    public Subscription handle(UUID userId, UUID planId, LocalDate endDate) {
        return tx.required(() -> {
            policy.assertNoActiveSubscription(subscriptionRepository.findActiveByUserId(userId));

            Plan plan = planRepository.findById(planId)
                    .orElseThrow(() -> new NotFoundException("Plan not found: " + planId));

            var today = LocalDate.now(clock);

            Subscription created = subscriptionRepository.save(new Subscription(
                    UUID.randomUUID(),
                    userId,
                    plan.id(),
                    SubscriptionStatus.ACTIVE,
                    today,
                    endDate
            ));

            boolean paymentSuccess = plan.name().isFree() || MockPaymentLogic.shouldSucceed();
            policy.assertPaidPlanRequiresPayment(plan.name(), paymentSuccess);

            if (plan.name().isFree()) {
                return created;
            }

            paymentRepository.save(MockPaymentLogic.successPaymentFor(created.id(), plan.priceCents()));
            return created;
        });
    }

    static final class MockPaymentLogic {
        static boolean shouldSucceed() {
            return true;
        }
        static Payment successPaymentFor(UUID subscriptionId, long amountCents) {
            return new Payment(
                    UUID.randomUUID(),
                    subscriptionId,
                    amountCents,
                    PaymentStatus.SUCCESS,
                    java.time.Instant.now()
            );
        }
    }
}