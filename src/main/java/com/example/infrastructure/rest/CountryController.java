package com.example.infrastructure.rest;

import com.example.application.GetCountriesUseCase;
import com.example.domain.Country;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
public class CountryController {
    private final GetCountriesUseCase useCase;

    public CountryController(GetCountriesUseCase useCase) {
        this.useCase = useCase;
    }

    @GetMapping("/countries/load")
    public List<Country> loadCountries() {
        return useCase.execute();
    }
}
