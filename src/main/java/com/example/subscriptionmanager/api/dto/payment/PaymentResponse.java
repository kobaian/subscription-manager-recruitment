package com.example.subscriptionmanager.api.dto.payment;

import com.example.subscriptionmanager.domain.model.payment.PaymentStatus;

import java.time.Instant;
import java.util.UUID;

public record PaymentResponse(
        UUID id,
        UUID subscriptionId,
        long amountCents,
        PaymentStatus status,
        Instant timestamp
) { }