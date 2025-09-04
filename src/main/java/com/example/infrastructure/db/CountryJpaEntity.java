package com.example.infrastructure.db;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter @Setter
public class CountryJpaEntity {
    @Id
    private String code;
    private String name;
}
