package com.example.postservice.client;

import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
public class UserClient {

    private final RestClient restClient;

    public UserClient(RestClient.Builder builder) {
        this.restClient = builder
                .baseUrl("http://localhost:8081")
                .build();
    }

    public UserDetails getUserByEmail(String email) {
        return restClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path("/api/users/by-email")
                        .queryParam("email", email)
                        .build())
                .retrieve()
                .body(UserDetails.class);
    }

    public record UserDetails(Long id, String name) {}
}