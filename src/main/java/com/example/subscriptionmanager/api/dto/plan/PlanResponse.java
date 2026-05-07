package com.example.subscriptionmanager.api.dto.plan;

import com.example.subscriptionmanager.domain.model.plan.BillingPeriod;
import com.example.subscriptionmanager.domain.model.plan.PlanName;

import java.util.UUID;

public record PlanResponse(
        UUID id,
        PlanName name,
        long priceCents,
        BillingPeriod billingPeriod,
        int maxProjects
) { }