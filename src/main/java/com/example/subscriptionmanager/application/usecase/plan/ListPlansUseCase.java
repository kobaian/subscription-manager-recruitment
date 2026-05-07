package com.example.subscriptionmanager.application.usecase.plan;

import com.example.subscriptionmanager.domain.model.plan.Plan;
import com.example.subscriptionmanager.domain.port.PlanRepository;

import java.util.List;

public class ListPlansUseCase {

    private final PlanRepository planRepository;

    public ListPlansUseCase(PlanRepository planRepository) {
        this.planRepository = planRepository;
    }

    public List<Plan> handle() {
        return planRepository.findAll();
    }
}