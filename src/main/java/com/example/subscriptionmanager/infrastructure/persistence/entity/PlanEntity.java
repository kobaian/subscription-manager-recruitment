package com.example.subscriptionmanager.infrastructure.persistence.entity;

import jakarta.persistence.*;

import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "plans")
public class PlanEntity {

    @Id
    private UUID id;

    @Column(nullable = false, length = 30)
    private String name;

    @Column(name = "price_cents", nullable = false)
    private long priceCents;

    @Column(name = "billing_period", nullable = false, length = 20)
    private String billingPeriod;

    @Column(name = "max_projects", nullable = false)
    private int maxProjects;

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    @PrePersist
    void onCreate() {
        this.createdAt = Instant.now();
    }

    protected PlanEntity() { }

    public PlanEntity(UUID id, String name, long priceCents, String billingPeriod, int maxProjects) {
        this.id = id;
        this.name = name;
        this.priceCents = priceCents;
        this.billingPeriod = billingPeriod;
        this.maxProjects = maxProjects;
    }

    public UUID getId() { return id; }
    public String getName() { return name; }
    public long getPriceCents() { return priceCents; }
    public String getBillingPeriod() { return billingPeriod; }
    public int getMaxProjects() { return maxProjects; }
    public Instant getCreatedAt() { return createdAt; }
}