package com.example.domain;

import com.example.domain.ports.CountryRepositoryPort;
import com.example.infrastructure.soap.CountrySoapClient;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

import java.util.List;

@Service
public class CountryService {

    private final CountrySoapClient soapClient;
    private final CountryRepositoryPort repository;

    public CountryService(CountrySoapClient soapClient, CountryRepositoryPort repository) {
        this.soapClient = soapClient;
        this.repository = repository;
    }

    public Mono<List<Country>> loadCountries() {
        //TODO: micodigo
        Mono<String> result = soapClient.fetchCountries();
        return null;
//        return soapClient.fetchCountries()
//                .map(this::parseSoapResponse) // tu parser de XML -> List<Country>
//                .flatMapMany(Flux::fromIterable)
//                .map(repository::save) // si usas JPA bloqueante, ojo!
//                .collectList();
    }
}
