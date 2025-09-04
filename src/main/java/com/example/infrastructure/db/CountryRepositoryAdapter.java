package com.example.infrastructure.db;

import com.example.domain.Country;
import com.example.domain.ports.CountryRepositoryPort;
import org.springframework.stereotype.Component;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class CountryRepositoryAdapter implements CountryRepositoryPort {

    private final CountryRepositoryJpa repository;

    public CountryRepositoryAdapter(CountryRepositoryJpa repository) {
        this.repository = repository;
    }

    @Override
    public void saveAll(List<Country> countries) {
        List<CountryJpaEntity> entities = countries.stream().map(c -> {
            CountryJpaEntity e = new CountryJpaEntity();
            e.setCode(c.getCode());
            e.setName(c.getName());
            return e;
        }).collect(Collectors.toList());

        repository.saveAll(entities);
    }
}
