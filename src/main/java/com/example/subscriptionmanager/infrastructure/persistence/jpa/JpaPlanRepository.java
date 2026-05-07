package com.example.subscriptionmanager.infrastructure.persistence.jpa;

import com.example.subscriptionmanager.domain.model.plan.Plan;
import com.example.subscriptionmanager.domain.port.PlanRepository;
import com.example.subscriptionmanager.infrastructure.persistence.mapper.PlanMapper;
import com.example.subscriptionmanager.infrastructure.persistence.springdata.SpringDataPlanRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public class JpaPlanRepository implements PlanRepository {

    private final SpringDataPlanRepository repo;

    public JpaPlanRepository(SpringDataPlanRepository repo) {
        this.repo = repo;
    }

    @Override
    public List<Plan> findAll() {
        return repo.findAll().stream().map(PlanMapper::toDomain).toList();
    }

    @Override
    public Optional<Plan> findById(UUID id) {
        return repo.findById(id).map(PlanMapper::toDomain);
    }

    @Override
    public Plan save(Plan plan) {
        return PlanMapper.toDomain(repo.save(PlanMapper.toEntity(plan)));
    }
}