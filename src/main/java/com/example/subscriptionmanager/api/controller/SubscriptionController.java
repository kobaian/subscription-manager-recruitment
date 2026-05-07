package com.example.subscriptionmanager.api.controller;

import com.example.subscriptionmanager.api.assembler.SubscriptionResponseAssembler;
import com.example.subscriptionmanager.api.dto.subscription.*;
import com.example.subscriptionmanager.application.usecase.subscription.*;
import com.example.subscriptionmanager.domain.model.subscription.Subscription;
import jakarta.validation.Valid;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("me/subscriptions")
public class SubscriptionController {

    private final CreateSubscriptionUseCase createSubscription;
    private final GetMySubscriptionsUseCase getMe;
    private final ChangePlanUseCase changePlan;
    private final CancelSubscriptionUseCase cancel;

    public SubscriptionController(
            CreateSubscriptionUseCase createSubscription,
            GetMySubscriptionsUseCase getMe,
            ChangePlanUseCase changePlan,
            CancelSubscriptionUseCase cancel
    ) {
        this.createSubscription = createSubscription;
        this.getMe = getMe;
        this.changePlan = changePlan;
        this.cancel = cancel;
    }

    @GetMapping()
    public List<SubscriptionResponse> me(
            @AuthenticationPrincipal Jwt jwt
    ) {
        return getMe.handle(UUID.fromString(jwt.getSubject()))
                .stream()
                .map(SubscriptionResponseAssembler::toResponse)
                .toList();
    }

    @PostMapping()
    public SubscriptionResponse create(
            @AuthenticationPrincipal Jwt jwt,
            @RequestBody @Valid CreateSubscriptionRequest req
    ) {
        Subscription s = createSubscription.handle(UUID.fromString(jwt.getSubject()), req.planId(), req.endDate());
        return SubscriptionResponseAssembler.toResponse(s);
    }

    @PostMapping("/change-plan")
    public SubscriptionResponse changePlan(
            @AuthenticationPrincipal Jwt jwt,
            @RequestBody @Valid ChangePlanRequest req
    ) {
        Subscription s = changePlan.handle(UUID.fromString(jwt.getSubject()), req.newPlanId(), req.newEndDate());
        return SubscriptionResponseAssembler.toResponse(s);
    }

    @PostMapping("/cancel")
    public SubscriptionResponse cancel(@AuthenticationPrincipal Jwt jwt) {
        Subscription s = cancel.handle(UUID.fromString(jwt.getSubject()));
        return SubscriptionResponseAssembler.toResponse(s);
    }
}