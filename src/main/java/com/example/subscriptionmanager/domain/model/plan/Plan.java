package com.example.subscriptionmanager.domain.model.plan;

import java.util.UUID;

public record Plan(
        UUID id,
        PlanName name,
        long priceCents,
        BillingPeriod billingPeriod,
        int maxProjects
) { }