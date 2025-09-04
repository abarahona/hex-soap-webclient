package com.example.infrastructure.soap;

import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@Component
public class CountrySoapClient {

    private final WebClient webClient;

    public CountrySoapClient(WebClient.Builder builder) {
        this.webClient = builder.baseUrl("http://webservices.oorsprong.org/websamples.countryinfo").build();
    }

    public Mono<String> fetchCountries() {
        String body = """
            <soap:Envelope xmlns:soap="http://schemas.xmlsoap.org/soap/envelope/">
              <soap:Body>
                <ListOfCountryNamesByCode xmlns="http://www.oorsprong.org/websamples.countryinfo"/>
              </soap:Body>
            </soap:Envelope>
            """;

        Mono<String>  result = webClient.post()
                .uri("/CountryInfoService.wso")
                .header("Content-Type", "text/xml; charset=utf-8")
                .header("SOAPAction", "http://www.oorsprong.org/websamples.countryinfo/ListOfCountryNamesByCode")
                .bodyValue(body)
                .retrieve()
                .bodyToMono(String.class);
        return result;
    }
}
