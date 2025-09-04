package com.example.infrastructure.soap;

import com.example.domain.Country;
import com.example.domain.ports.CountrySoapPort;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class CountrySoapAdapter implements CountrySoapPort {

    private final WebClient webClient;

    public CountrySoapAdapter(WebClient.Builder builder) {
        this.webClient = builder.baseUrl("http://webservices.oorsprong.org/websamples.countryinfo")
                                .build();
    }

    @Override
    public Mono<String> fetchCountries() {
        String soapRequest =
                """
                <soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/"
                                  xmlns:web="http://www.oorsprong.org/websamples.countryinfo">
                   <soapenv:Header/>
                   <soapenv:Body>
                      <web:ListOfCountryNamesByCode/>
                   </soapenv:Body>
                </soapenv:Envelope>
                """;

        Mono<String> response = webClient.post()
                .uri("/CountryInfoService.wso")
                .header("Content-Type", "text/xml; charset=utf-8")
                .header("SOAPAction", "http://www.oorsprong.org/websamples.countryinfo/ListOfCountryNamesByCode")
                .bodyValue(soapRequest)
                .retrieve()
                .bodyToMono(String.class);
                //.block();
        return response;
//        return response.lines()
//                .filter(line -> line.contains("sISOCode"))
//                .map(line -> {
//                    String code = line.replaceAll(".*<m:sISOCode>(.*?)</m:sISOCode>.*", "$1");
//                    String name = line.replaceAll(".*<m:sName>(.*?)</m:sName>.*", "$1");
//                    return new Country(code, name);
//                })
//                .collect(Collectors.toList());
    }
}
