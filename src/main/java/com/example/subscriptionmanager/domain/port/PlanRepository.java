package com.example.subscriptionmanager.domain.port;

import com.example.subscriptionmanager.domain.model.plan.Plan;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface PlanRepository {
    List<Plan> findAll();
    Optional<Plan> findById(UUID id);
    Plan save(Plan plan);
}