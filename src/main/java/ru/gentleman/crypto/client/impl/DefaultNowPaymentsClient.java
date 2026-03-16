package ru.gentleman.crypto.client.impl;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Service;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestClient;
import ru.gentleman.common.exception.ServiceUnavailableException;
import ru.gentleman.crypto.client.NowPaymentsClient;
import ru.gentleman.crypto.dto.CreateCryptoPaymentRequest;
import ru.gentleman.crypto.dto.CreateCryptoPaymentResponse;

import java.nio.charset.StandardCharsets;

@Slf4j
@Service
@CircuitBreaker(name = "nowPaymentsClient")
public class DefaultNowPaymentsClient implements NowPaymentsClient {

    private final RestClient restClient;

    public DefaultNowPaymentsClient(@Value("${url.now-payments}") String url,
                                    @Value("${api.key}") String apiKey) {
        this.restClient = RestClient.builder()
                .baseUrl(url)
                .defaultHeader("x-api-key",apiKey)
                .build();
    }

    @Override
    public CreateCryptoPaymentResponse create(CreateCryptoPaymentRequest createCryptoPaymentRequest) {
        log.info("create {}", createCryptoPaymentRequest);
        try {
            return this.restClient.post()
                    .uri("/invoice")
                    .body(createCryptoPaymentRequest)
                    .retrieve()
                    .onStatus(HttpStatusCode::isError, (request, response) -> {
                        String errorBody = new String(response.getBody().readAllBytes(), StandardCharsets.UTF_8);
                        log.error("API Error: status={}, body={}", response.getStatusCode(), errorBody);

                        throw new RuntimeException("NowPayments API error: " + errorBody);
                    })
                    .body(CreateCryptoPaymentResponse.class);
        } catch (ResourceAccessException e) {
            log.error("get error ", e);
            throw new ServiceUnavailableException();
        }
    }
}
