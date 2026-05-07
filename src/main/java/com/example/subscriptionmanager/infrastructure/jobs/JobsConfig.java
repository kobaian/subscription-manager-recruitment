package com.example.subscriptionmanager.infrastructure.jobs;

import com.example.subscriptionmanager.application.usecase.subscription.ExpireSubscriptionsUseCase;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class JobsConfig {

    @Bean
    SubscriptionExpiryJob subscriptionExpiryJob(ExpireSubscriptionsUseCase useCase) {
        return new SubscriptionExpiryJob(useCase);
    }
}