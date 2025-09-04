package com.example.domain.ports;

import com.example.domain.Country;
import java.util.List;

public interface CountryRepositoryPort {
    void saveAll(List<Country> countries);
}
