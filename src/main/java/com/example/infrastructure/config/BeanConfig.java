package com.example.infrastructure.config;

import com.example.application.GetCountriesUseCase;
import com.example.domain.ports.CountryRepositoryPort;
import com.example.domain.ports.CountrySoapPort;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BeanConfig {
    @Bean
    GetCountriesUseCase getCountriesUseCase(CountrySoapPort soapPort, CountryRepositoryPort repoPort) {
        return new GetCountriesUseCase(soapPort, repoPort);
    }
}
