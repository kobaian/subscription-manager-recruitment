package com.example.subscriptionmanager.infrastructure.persistence.mapper;

import com.example.subscriptionmanager.domain.model.plan.BillingPeriod;
import com.example.subscriptionmanager.domain.model.plan.Plan;
import com.example.subscriptionmanager.domain.model.plan.PlanName;
import com.example.subscriptionmanager.infrastructure.persistence.entity.PlanEntity;

import java.time.Instant;

public final class PlanMapper {
    private PlanMapper() { }

    public static Plan toDomain(PlanEntity e) {
        return new Plan(
                e.getId(),
                PlanName.valueOf(e.getName()),
                e.getPriceCents(),
                BillingPeriod.valueOf(e.getBillingPeriod()),
                e.getMaxProjects()
        );
    }

    public static PlanEntity toEntity(Plan d) {
        return new PlanEntity(
                d.id(),
                d.name().name(),
                d.priceCents(),
                d.billingPeriod().name(),
                d.maxProjects()
        );
    }
}