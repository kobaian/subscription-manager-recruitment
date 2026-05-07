package com.example.subscriptionmanager.application.usecase.payment;

import com.example.subscriptionmanager.domain.model.payment.Payment;
import com.example.subscriptionmanager.domain.port.PaymentRepository;

import java.util.List;
import java.util.UUID;

public class ListPaymentsForSubscriptionUseCase {

    private final PaymentRepository paymentRepository;

    public ListPaymentsForSubscriptionUseCase(PaymentRepository paymentRepository) {
        this.paymentRepository = paymentRepository;
    }

    public List<Payment> handle(UUID subscriptionId) {
        return paymentRepository.findBySubscriptionId(subscriptionId);
    }
}