package com.pragma.service;

import com.pragma.domain.Request;
import com.pragma.infrastructure.WebClientConfig;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

import java.util.UUID;

@Service
public class RequestService {
    private final WebClientConfig webClientConfig;

    public RequestService(WebClientConfig webClientConfig) {
        this.webClientConfig = webClientConfig;
    }

    public Mono<String> handleRequest(Request request) {
        String idempotencyKey = UUID.randomUUID().toString();
        // Persistir la solicitud con la clave de idempotencia
        // Aquí iría la lógica para persistir la solicitud
        return Mono.just("Solicitud persistida con clave de idempotencia: " + idempotencyKey);
    }
}