package com.jhonel.claimservice.controller;

import com.jhonel.claimservice.domain.Claim;
import com.jhonel.claimservice.service.ClaimService;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.math.BigDecimal;

@RestController
@RequestMapping("/claims")
@Validated
public class ClaimController {
    private final ClaimService service;

    public ClaimController(ClaimService service) {
        this.service = service;
    }

    // DTO inmutable usando record
    private record CreateClaimRequest(@NotBlank String policyId,
                                      @Min(1) BigDecimal amount) {}

    @GetMapping
    public Flux<Claim> all() {
        return service.findAll();
    }

    @PostMapping
    public Mono<Claim> create(@RequestBody CreateClaimRequest req) {
        return service.create(req.policyId(), req.amount());
    }
}
