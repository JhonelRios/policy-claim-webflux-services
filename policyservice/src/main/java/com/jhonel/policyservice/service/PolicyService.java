package com.jhonel.policyservice.service;

import com.jhonel.policyservice.domain.Policy;
import com.jhonel.policyservice.domain.PolicyStatus;
import com.jhonel.policyservice.repository.InMemoryPolicyRepository;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.Comparator;

@Service
public class PolicyService {
    private final InMemoryPolicyRepository repository;

    public PolicyService(InMemoryPolicyRepository inMemoryPolicyRepository) {
        this.repository = inMemoryPolicyRepository;
    }

    public Mono<Policy> getById(String id) {
        return Mono.justOrEmpty(repository.findById(id));
    }

    public Flux<Policy> getActivePoliciesSorted() {
        var active = repository.findAll().stream()
                .filter(p -> p.status() == PolicyStatus.ACTIVE)
                .sorted(Comparator.comparing(Policy::holderName))
                .toList();

        return Flux.fromIterable(active);
    }
}
