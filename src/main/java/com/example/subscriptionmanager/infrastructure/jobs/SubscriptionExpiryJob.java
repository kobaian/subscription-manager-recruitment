package com.example.subscriptionmanager.infrastructure.jobs;

import com.example.subscriptionmanager.application.usecase.subscription.ExpireSubscriptionsUseCase;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;

public class SubscriptionExpiryJob {

    private static final Logger log = LoggerFactory.getLogger(SubscriptionExpiryJob.class);

    private final ExpireSubscriptionsUseCase expire;

    public SubscriptionExpiryJob(ExpireSubscriptionsUseCase expire) {
        this.expire = expire;
    }

    @Scheduled(cron = "0 0 2 * * *") // daily at 02:00
    public void run() {
        int count = expire.handle();
        log.info("SubscriptionExpiryJob expired {} subscriptions", count);
    }
}