package com.delivery.apigateway.controllers;

import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api")
public class GatewayController {

    // Les clients HTTP vers chaque microservice
    private final WebClient colisClient = WebClient.create("http://localhost:8081");
    private final WebClient adminClient = WebClient.create("http://localhost:8083");
    private final WebClient livraisonClient = WebClient.create("http://localhost:8082");

    // ================== COLIS-SERVICE (8081) ==================

    @GetMapping("/colis")
    public Mono<ResponseEntity<String>> getColis() {
        return colisClient.get()
                .uri("/api/colis")
                .retrieve()
                .toEntity(String.class);
    }

    @PostMapping(value = "/colis", consumes = MediaType.APPLICATION_JSON_VALUE)
    public Mono<ResponseEntity<String>> createColis(@RequestBody String body) {
        return colisClient.post()
                .uri("/api/colis")
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue(body)
                .retrieve()
                .toEntity(String.class);
    }

    // ================== ADMIN-SERVICE (8083) ==================

    @GetMapping("/admin/colis")
    public Mono<ResponseEntity<String>> getAdminColis() {
        return adminClient.get()
                .uri("/api/admin/colis")
                .retrieve()
                .toEntity(String.class);
    }

    @GetMapping("/admin/stats")
    public Mono<ResponseEntity<String>> getAdminStats() {
        return adminClient.get()
                .uri("/api/admin/stats")
                .retrieve()
                .toEntity(String.class);
    }

    // ================== LIVRAISON-SERVICE (8082) ==================

    @GetMapping("/livraisons")
    public Mono<ResponseEntity<String>> getLivraisons() {
        return livraisonClient.get()
                .uri("/api/livraisons")
                .retrieve()
                .toEntity(String.class);
    }
}
