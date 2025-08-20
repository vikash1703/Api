package com.vikash.api.controller;

import lombok.RequiredArgsConstructor;
import lombok.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.reactive.function.client.WebClient;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class GatewayController {

    private final WebClient.Builder webClientBuilder;

    @Value("${service.user.url}")     private String userServiceUrl;
    @Value("${service.order.url}")    private String orderServiceUrl;
    @Value("${service.payment.url}")  private String paymentServiceUrl;
    @Value("${service.inventory.url}")private String inventoryServiceUrl;
    @Value("${service.notification.url}") private String notificationServiceUrl;

    @GetMapping("/users/{id}")
    public ResponseEntity<String> getUser(@PathVariable String id) {
        return webClientBuilder.build()
                .get()
                .uri(userServiceUrl + "/api/users/" + id)
                .retrieve()
                .toEntity(String.class)
                .block();
    }

    @GetMapping("/orders/{id}")
    public ResponseEntity<String> getOrder(@PathVariable String id) {
        return webClientBuilder.build()
                .get()
                .uri(orderServiceUrl + "/api/orders/" + id)
                .retrieve()
                .toEntity(String.class)
                .block();
    }

    @PostMapping("/payments")
    public ResponseEntity<String> createPayment(@RequestBody String body) {
        return webClientBuilder.build()
                .post()
                .uri(paymentServiceUrl + "/api/payments")
                .bodyValue(body)
                .retrieve()
                .toEntity(String.class)
                .block();
    }

    @GetMapping("/inventory/{sku}")
    public ResponseEntity<String> checkInventory(@PathVariable String sku) {
        return webClientBuilder.build()
                .get()
                .uri(inventoryServiceUrl + "/api/inventory/" + sku)
                .retrieve()
                .toEntity(String.class)
                .block();
    }

    @PostMapping("/notifications")
    public ResponseEntity<String> notify(@RequestBody String body) {
        return webClientBuilder.build()
                .post()
                .uri(notificationServiceUrl + "/api/notification")
                .bodyValue(body)
                .retrieve()
                .toEntity(String.class)
                .block();
    }
}
