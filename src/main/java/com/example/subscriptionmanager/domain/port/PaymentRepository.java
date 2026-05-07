package com.example.subscriptionmanager.domain.port;

import com.example.subscriptionmanager.domain.model.payment.Payment;

import java.util.List;
import java.util.UUID;

public interface PaymentRepository {
    Payment save(Payment payment);
    List<Payment> findBySubscriptionId(UUID subscriptionId);
}