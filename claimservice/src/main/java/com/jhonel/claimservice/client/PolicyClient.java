package com.jhonel.claimservice.client;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@Component
public class PolicyClient {
    private final WebClient webClient;
    private final String baseUrl;

    public PolicyClient(WebClient webClient, @Value("${policy.base-url:http://localhost:8081}") String baseUrl) {
        this.webClient = webClient;
        this.baseUrl = baseUrl;
    }

    public Mono<Boolean> policyExists(String policyId) {
        return webClient.get()
                .uri(baseUrl + "/policies" + policyId + "/exists")
                .retrieve()
                .bodyToMono(Boolean.class)
                .onErrorReturn(false);
    }
}
