package com.example.subscriptionmanager.infrastructure.persistence.jpa;

import com.example.subscriptionmanager.domain.model.payment.Payment;
import com.example.subscriptionmanager.domain.port.PaymentRepository;
import com.example.subscriptionmanager.infrastructure.persistence.mapper.PaymentMapper;
import com.example.subscriptionmanager.infrastructure.persistence.springdata.SpringDataPaymentRepository;

import java.util.List;
import java.util.UUID;

public class JpaPaymentRepository implements PaymentRepository {

    private final SpringDataPaymentRepository repo;

    public JpaPaymentRepository(SpringDataPaymentRepository repo) {
        this.repo = repo;
    }

    @Override
    public Payment save(Payment payment) {
        return PaymentMapper.toDomain(repo.save(PaymentMapper.toEntity(payment)));
    }

    @Override
    public List<Payment> findBySubscriptionId(UUID subscriptionId) {
        return repo.findBySubscriptionIdOrderByCreatedAtDesc(subscriptionId).stream()
                .map(PaymentMapper::toDomain)
                .toList();
    }
}