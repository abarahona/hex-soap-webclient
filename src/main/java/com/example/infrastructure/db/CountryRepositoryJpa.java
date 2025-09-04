package com.example.infrastructure.db;

import org.springframework.data.jpa.repository.JpaRepository;

public interface CountryRepositoryJpa extends JpaRepository<CountryJpaEntity, String> {
}
