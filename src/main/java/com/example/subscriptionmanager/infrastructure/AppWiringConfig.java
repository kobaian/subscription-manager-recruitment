package com.example.subscriptionmanager.infrastructure;

import com.example.subscriptionmanager.application.usecase.auth.LoginUseCase;
import com.example.subscriptionmanager.application.usecase.auth.RegisterUserUseCase;
import com.example.subscriptionmanager.application.usecase.payment.ListPaymentsForSubscriptionUseCase;
import com.example.subscriptionmanager.application.usecase.payment.MockPayUseCase;
import com.example.subscriptionmanager.application.usecase.plan.CreatePlanUseCase;
import com.example.subscriptionmanager.application.usecase.plan.ListPlansUseCase;
import com.example.subscriptionmanager.application.usecase.subscription.*;
import com.example.subscriptionmanager.domain.model.subscription.SubscriptionPolicy;
import com.example.subscriptionmanager.domain.model.user.PasswordHasher;
import com.example.subscriptionmanager.domain.port.*;
import com.example.subscriptionmanager.infrastructure.persistence.jpa.*;
import com.example.subscriptionmanager.infrastructure.persistence.springdata.*;
import com.example.subscriptionmanager.infrastructure.security.JwtService;
import com.example.subscriptionmanager.infrastructure.time.SpringTransactionalRunner;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.transaction.support.TransactionTemplate;

import java.time.Clock;

@Configuration
public class AppWiringConfig {

    @Bean
    SubscriptionPolicy subscriptionPolicy() {
        return new SubscriptionPolicy();
    }

    @Bean
    UserRepository userRepository(SpringDataUserRepository repo) {
        return new JpaUserRepository(repo);
    }

    @Bean
    PlanRepository planRepository(SpringDataPlanRepository repo) {
        return new JpaPlanRepository(repo);
    }

    @Bean
    SubscriptionRepository subscriptionRepository(SpringDataSubscriptionRepository repo) {
        return new JpaSubscriptionRepository(repo);
    }

    @Bean
    PaymentRepository paymentRepository(SpringDataPaymentRepository repo) {
        return new JpaPaymentRepository(repo);
    }

    @Bean
    TransactionalRunner transactionalRunner(TransactionTemplate template) {
        return new SpringTransactionalRunner(template);
    }

    @Bean
    PasswordHasher passwordHasher(PasswordEncoder encoder) {
        return encoder::encode;
    }

    @Bean
    RegisterUserUseCase registerUserUseCase(UserRepository users, PasswordHasher hasher, TransactionalRunner tx) {
        return new RegisterUserUseCase(users, hasher, tx);
    }

    @Bean
    LoginUseCase loginUseCase(AuthenticationManager am, UserRepository users, JwtService jwt) {
        return new LoginUseCase(am, users, jwt);
    }

    @Bean
    ListPlansUseCase listPlansUseCase(PlanRepository plans) {
        return new ListPlansUseCase(plans);
    }

    @Bean
    CreatePlanUseCase createPlanUseCase(PlanRepository plans, TransactionalRunner tx) {
        return new CreatePlanUseCase(plans, tx);
    }

    @Bean
    CreateSubscriptionUseCase createSubscriptionUseCase(
            SubscriptionRepository subs, PlanRepository plans, PaymentRepository payments,
            TransactionalRunner tx, Clock clock, SubscriptionPolicy policy
    ) {
        return new CreateSubscriptionUseCase(subs, plans, payments, tx, clock, policy);
    }

    @Bean
    ChangePlanUseCase changePlanUseCase(
            SubscriptionRepository subs, PlanRepository plans, PaymentRepository payments,
            TransactionalRunner tx, Clock clock, SubscriptionPolicy policy
    ) {
        return new ChangePlanUseCase(subs, plans, payments, tx, clock, policy);
    }

    @Bean
    CancelSubscriptionUseCase cancelSubscriptionUseCase(
            SubscriptionRepository subs, TransactionalRunner tx, SubscriptionPolicy policy
    ) {
        return new CancelSubscriptionUseCase(subs, tx, policy);
    }

    @Bean
    GetMySubscriptionsUseCase getMySubscriptionsUseCase(SubscriptionRepository subs) {
        return new GetMySubscriptionsUseCase(subs);
    }

    @Bean
    ExpireSubscriptionsUseCase expireSubscriptionsUseCase(
            SubscriptionRepository subs, TransactionalRunner tx, Clock clock
    ) {
        return new ExpireSubscriptionsUseCase(subs, tx, clock);
    }

    @Bean
    MockPayUseCase mockPayUseCase(PaymentRepository payments, TransactionalRunner tx) {
        return new MockPayUseCase(payments, tx);
    }

    @Bean
    ListPaymentsForSubscriptionUseCase listPaymentsForSubscriptionUseCase(PaymentRepository payments) {
        return new ListPaymentsForSubscriptionUseCase(payments);
    }

    @Bean
    Clock clock() {
        return Clock.systemUTC();
    }
}