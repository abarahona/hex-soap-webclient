package com.example.domain.ports;

import com.example.domain.Country;
import reactor.core.publisher.Mono;

import java.util.List;

public interface CountrySoapPort {
    Mono<String> fetchCountries();
}
