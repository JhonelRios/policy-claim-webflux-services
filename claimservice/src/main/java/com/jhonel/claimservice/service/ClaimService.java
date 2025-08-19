package com.jhonel.claimservice.service;

import com.jhonel.claimservice.client.PolicyClient;
import com.jhonel.claimservice.domain.Claim;
import com.jhonel.claimservice.domain.ClaimStatus;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.math.BigDecimal;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class ClaimService {
    private final PolicyClient policyClient;
    private final Map<String, Claim> data = new ConcurrentHashMap<>();

    public ClaimService(PolicyClient policyClient) {
        this.policyClient = policyClient;
    }

    public Flux<Claim> findAll() {
        return Flux.fromIterable(data.values());
    }

    public Mono<Claim> create(String policyId, BigDecimal amount) {
        return policyClient.policyExists(policyId)
                .flatMap(exists -> {
                    if (exists) {
                        Claim claim = new Claim(UUID.randomUUID().toString(), policyId, amount, ClaimStatus.OPEN);
                        return Mono.just(claim);
                    } else {
                        return Mono.error(new IllegalArgumentException("Policy not found: " + policyId));
                    }
                });
    }
}
