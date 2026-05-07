package com.example.subscriptionmanager.application.usecase.subscription;

import com.example.subscriptionmanager.domain.model.subscription.Subscription;
import com.example.subscriptionmanager.domain.port.SubscriptionRepository;
import com.example.subscriptionmanager.domain.port.TransactionalRunner;

import java.time.Clock;
import java.time.LocalDate;
import java.util.List;

public class ExpireSubscriptionsUseCase {

    private final SubscriptionRepository subscriptionRepository;
    private final TransactionalRunner tx;
    private final Clock clock;

    public ExpireSubscriptionsUseCase(
            SubscriptionRepository subscriptionRepository,
            TransactionalRunner tx,
            Clock clock
    ) {
        this.subscriptionRepository = subscriptionRepository;
        this.tx = tx;
        this.clock = clock;
    }

    public int handle() {
        return tx.required(() -> {
            LocalDate today = LocalDate.now(clock);
            List<Subscription> candidates = subscriptionRepository.findActiveWithEndDateBefore(today);

            List<Subscription> expired = candidates.stream()
                    .map(s -> s.expireIfEnded(today))
                    .toList();

            subscriptionRepository.saveAll(expired);
            return expired.size();
        });
    }
}