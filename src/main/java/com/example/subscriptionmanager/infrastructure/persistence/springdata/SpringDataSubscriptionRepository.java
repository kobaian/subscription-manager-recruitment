package com.example.subscriptionmanager.infrastructure.persistence.springdata;

import com.example.subscriptionmanager.infrastructure.persistence.entity.SubscriptionEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface SpringDataSubscriptionRepository extends JpaRepository<SubscriptionEntity, UUID> {
    Optional<SubscriptionEntity> findFirstByUserIdAndStatusOrderByStartDateDesc(UUID userId, String status);
    List<SubscriptionEntity> findByUserIdOrderByStartDateDesc(UUID userId);
    List<SubscriptionEntity> findByStatusAndEndDateBefore(String status, LocalDate today);
}