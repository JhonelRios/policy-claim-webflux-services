package com.jhonel.policyservice.controller;

import com.jhonel.policyservice.domain.Policy;
import com.jhonel.policyservice.service.PolicyService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/policies")
public class PolicyController {
    private final PolicyService policyService;

    public PolicyController(PolicyService policyService) {
        this.policyService = policyService;
    }

    @GetMapping("/{id}")
    public Mono<Policy> getById(@PathVariable String id) {
        return policyService.getById(id);
    }

    @GetMapping("/active")
    public Flux<Policy> getAllActive() {
        return policyService.getActivePoliciesSorted();
    }

    @GetMapping("/{id}/exists")
    @ResponseStatus(HttpStatus.OK)
    public Mono<Boolean> existsById(@PathVariable String id) {
        return policyService.getById(id).map(p -> true).defaultIfEmpty(false);
    }
}
