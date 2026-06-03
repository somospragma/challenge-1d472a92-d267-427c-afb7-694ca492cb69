package com.pragma.service;

import com.pragma.domain.Request;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

@SpringBootTest
class RequestServiceTest {

    @Autowired
    private RequestService requestService;

    @Test
    void handleRequest_shouldReturnPersistedRequest() {
        Request request = new Request(UUID.randomUUID(), "idempotencyKey", "web", "payload");
        Mono<String> result = requestService.handleRequest(request);

        StepVerifier.create(result)
               .expectNextMatches(response -> response.contains("Solicitud persistida"))
               .verifyComplete();
    }
}