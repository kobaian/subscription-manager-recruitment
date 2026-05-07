package com.example.subscriptionmanager.infrastructure.persistence.entity;

import jakarta.persistence.*;

import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "payments",
        indexes = @Index(name = "idx_payments_subscription_id", columnList = "subscription_id")
)
public class PaymentEntity {

    @Id
    private UUID id;

    @Column(name = "subscription_id", nullable = false)
    private UUID subscriptionId;

    @Column(name = "amount_cents", nullable = false)
    private long amountCents;

    @Column(nullable = false, length = 20)
    private String status;

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    @PrePersist
    void onCreate() {
        this.createdAt = Instant.now();
    }

    protected PaymentEntity() { }

    public PaymentEntity(UUID id, UUID subscriptionId, long amountCents, String status) {
        this.id = id;
        this.subscriptionId = subscriptionId;
        this.amountCents = amountCents;
        this.status = status;
    }

    public UUID getId() { return id; }
    public UUID getSubscriptionId() { return subscriptionId; }
    public long getAmountCents() { return amountCents; }
    public String getStatus() { return status; }
    public Instant getCreatedAt() { return createdAt; }
}