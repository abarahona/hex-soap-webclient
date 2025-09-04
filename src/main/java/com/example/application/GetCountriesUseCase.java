package com.example.application;

import com.example.domain.Country;
import com.example.domain.ports.CountryRepositoryPort;
import com.example.domain.ports.CountrySoapPort;
import reactor.core.publisher.Mono;

import java.util.List;

public class GetCountriesUseCase {
    private final CountrySoapPort soapPort;
    private final CountryRepositoryPort repositoryPort;

    public GetCountriesUseCase(CountrySoapPort soapPort, CountryRepositoryPort repositoryPort) {
        this.soapPort = soapPort;
        this.repositoryPort = repositoryPort;
    }

    public List<Country> execute() {
        Mono<String> countries = soapPort.fetchCountries();
        repositoryPort.saveAll(countries);
        return countries;
    }
}
