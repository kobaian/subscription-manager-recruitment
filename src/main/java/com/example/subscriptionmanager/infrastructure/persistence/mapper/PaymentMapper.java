package com.example.subscriptionmanager.infrastructure.persistence.mapper;

import com.example.subscriptionmanager.domain.model.payment.Payment;
import com.example.subscriptionmanager.domain.model.payment.PaymentStatus;
import com.example.subscriptionmanager.infrastructure.persistence.entity.PaymentEntity;

public final class PaymentMapper {
    private PaymentMapper() { }

    public static Payment toDomain(PaymentEntity e) {
        return new Payment(
                e.getId(),
                e.getSubscriptionId(),
                e.getAmountCents(),
                PaymentStatus.valueOf(e.getStatus()),
                e.getCreatedAt()
        );
    }

    public static PaymentEntity toEntity(Payment d) {
        return new PaymentEntity(
                d.id(),
                d.subscriptionId(),
                d.amountCents(),
                d.status().name()
        );
    }
}