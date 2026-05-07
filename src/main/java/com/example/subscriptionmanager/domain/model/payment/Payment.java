package com.example.subscriptionmanager.domain.model.payment;

import java.time.Instant;
import java.util.UUID;

public record Payment(
        UUID id,
        UUID subscriptionId,
        long amountCents,
        PaymentStatus status,
        Instant timestamp
) { }