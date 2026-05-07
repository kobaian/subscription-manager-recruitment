package com.example.subscriptionmanager.infrastructure.persistence.springdata;

import com.example.subscriptionmanager.infrastructure.persistence.entity.PlanEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;
public interface SpringDataPlanRepository extends JpaRepository<PlanEntity, UUID> {
}