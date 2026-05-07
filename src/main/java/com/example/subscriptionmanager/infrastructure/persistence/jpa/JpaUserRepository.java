package com.example.subscriptionmanager.infrastructure.persistence.jpa;

import com.example.subscriptionmanager.domain.model.user.User;
import com.example.subscriptionmanager.domain.port.UserRepository;
import com.example.subscriptionmanager.infrastructure.persistence.mapper.UserMapper;
import com.example.subscriptionmanager.infrastructure.persistence.springdata.SpringDataUserRepository;

import java.util.Optional;
import java.util.UUID;

public class JpaUserRepository implements UserRepository {

    private final SpringDataUserRepository repo;

    public JpaUserRepository(SpringDataUserRepository repo) {
        this.repo = repo;
    }

    @Override
    public Optional<User> findByEmail(String email) {
        return repo.findByEmail(email).map(UserMapper::toDomain);
    }

    @Override
    public Optional<User> findById(UUID id) {
        return repo.findById(id).map(UserMapper::toDomain);
    }

    @Override
    public boolean existsByEmail(String email) {
        return repo.existsByEmail(email);
    }

    @Override
    public User save(User user) {
        return UserMapper.toDomain(repo.save(UserMapper.toEntity(user)));
    }
}