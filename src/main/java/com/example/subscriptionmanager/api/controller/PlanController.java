package com.example.subscriptionmanager.api.controller;

import com.example.subscriptionmanager.api.dto.plan.CreatePlanRequest;
import com.example.subscriptionmanager.api.dto.plan.PlanResponse;
import com.example.subscriptionmanager.application.usecase.plan.CreatePlanUseCase;
import com.example.subscriptionmanager.application.usecase.plan.ListPlansUseCase;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/plans")
public class PlanController {

    private final ListPlansUseCase listPlans;
    private final CreatePlanUseCase createPlan;

    public PlanController(ListPlansUseCase listPlans, CreatePlanUseCase createPlan) {
        this.listPlans = listPlans;
        this.createPlan = createPlan;
    }

    @GetMapping
    public List<PlanResponse> list() {
        return listPlans.handle().stream()
                .map(p -> new PlanResponse(p.id(), p.name(), p.priceCents(), p.billingPeriod(), p.maxProjects()))
                .toList();
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    @ResponseStatus(HttpStatus.CREATED)
    public PlanResponse create(@RequestBody @Valid CreatePlanRequest req) {
        var created = createPlan.handle(req.name(), req.priceCents(), req.billingPeriod(), req.maxProjects());
        return new PlanResponse(created.id(), created.name(), created.priceCents(), created.billingPeriod(), created.maxProjects());
    }
}