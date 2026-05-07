package com.example.subscriptionmanager.api.assembler;

import com.example.subscriptionmanager.api.dto.subscription.SubscriptionResponse;
import com.example.subscriptionmanager.domain.model.subscription.Subscription;

public final class SubscriptionResponseAssembler {

    public static SubscriptionResponse toResponse(
            Subscription s
    ) {
        return new SubscriptionResponse(s.id(), s.userId(), s.planId(), s.status(), s.startDate(), s.endDate());
    }
}
