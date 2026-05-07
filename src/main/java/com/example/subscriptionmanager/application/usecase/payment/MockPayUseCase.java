package com.example.subscriptionmanager.application.usecase.payment;

import com.example.subscriptionmanager.domain.model.payment.Payment;
import com.example.subscriptionmanager.domain.model.payment.PaymentStatus;
import com.example.subscriptionmanager.domain.port.PaymentRepository;
import com.example.subscriptionmanager.domain.port.TransactionalRunner;

import java.time.Instant;
import java.util.UUID;

public class MockPayUseCase {

    private final PaymentRepository paymentRepository;
    private final TransactionalRunner tx;

    public MockPayUseCase(PaymentRepository paymentRepository, TransactionalRunner tx) {
        this.paymentRepository = paymentRepository;
        this.tx = tx;
    }

    public Payment handle(UUID subscriptionId, long amountCents, boolean succeed) {
        return tx.required(() -> paymentRepository.save(new Payment(
                UUID.randomUUID(),
                subscriptionId,
                amountCents,
                succeed ? PaymentStatus.SUCCESS : PaymentStatus.FAILED,
                Instant.now()
        )));
    }
}