package com.example.subscriptionmanager.api.controller;

import com.example.subscriptionmanager.api.dto.payment.PayRequest;
import com.example.subscriptionmanager.api.dto.payment.PaymentResponse;
import com.example.subscriptionmanager.application.usecase.payment.ListPaymentsForSubscriptionUseCase;
import com.example.subscriptionmanager.application.usecase.payment.MockPayUseCase;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/payments")
public class PaymentController {

    private final MockPayUseCase pay;
    private final ListPaymentsForSubscriptionUseCase list;

    public PaymentController(MockPayUseCase pay, ListPaymentsForSubscriptionUseCase list) {
        this.pay = pay;
        this.list = list;
    }

    @PostMapping("/pay")
    public PaymentResponse pay(@RequestBody @Valid PayRequest req) {
        var p = pay.handle(req.subscriptionId(), req.amountCents(), req.succeed());
        return new PaymentResponse(p.id(), p.subscriptionId(), p.amountCents(), p.status(), p.timestamp());
    }

    @GetMapping("/{subscriptionId}")
    public List<PaymentResponse> get(@PathVariable UUID subscriptionId) {
        return list.handle(subscriptionId).stream()
                .map(p -> new PaymentResponse(p.id(), p.subscriptionId(), p.amountCents(), p.status(), p.timestamp()))
                .toList();
    }
}