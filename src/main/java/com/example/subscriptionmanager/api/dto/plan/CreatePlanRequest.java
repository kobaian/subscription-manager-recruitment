package com.example.subscriptionmanager.api.dto.plan;

import com.example.subscriptionmanager.domain.model.plan.BillingPeriod;
import com.example.subscriptionmanager.domain.model.plan.PlanName;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public record CreatePlanRequest(
        @NotNull PlanName name,
        @Min(0) long priceCents,
        @NotNull BillingPeriod billingPeriod,
        @Min(1) int maxProjects
) { }