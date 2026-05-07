package com.example.subscriptionmanager.domain.model.plan;

public enum PlanName {
    FREE,
    PRO,
    ENTERPRISE;

    public boolean isFree() {
        return this == FREE;
    }
}