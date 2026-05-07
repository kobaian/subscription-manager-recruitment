package com.example.subscriptionmanager.application.usecase.plan;

import com.example.subscriptionmanager.domain.model.plan.BillingPeriod;
import com.example.subscriptionmanager.domain.model.plan.Plan;
import com.example.subscriptionmanager.domain.model.plan.PlanName;
import com.example.subscriptionmanager.domain.port.PlanRepository;
import com.example.subscriptionmanager.domain.port.TransactionalRunner;

import java.util.UUID;

public class CreatePlanUseCase {

    private final PlanRepository planRepository;
    private final TransactionalRunner tx;

    public CreatePlanUseCase(PlanRepository planRepository, TransactionalRunner tx) {
        this.planRepository = planRepository;
        this.tx = tx;
    }

    public Plan handle(PlanName name, long priceCents, BillingPeriod billingPeriod, int maxProjects) {
        return tx.required(() -> planRepository.save(new Plan(UUID.randomUUID(), name, priceCents, billingPeriod, maxProjects)));
    }
}