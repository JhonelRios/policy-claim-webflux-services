package com.jhonel.policyservice.repository;

import com.jhonel.policyservice.domain.Policy;
import com.jhonel.policyservice.domain.PolicyStatus;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Repository
public class InMemoryPolicyRepository {
    private final Map<String, Policy> policies = new HashMap<>();

    public InMemoryPolicyRepository() {
        save(new Policy("P-100", "Ana Pérez", LocalDate.now().minusMonths(3), LocalDate.now().plusMonths(9), new BigDecimal("120.00"), PolicyStatus.ACTIVE));
        save(new Policy("P-200", "Luis Díaz", LocalDate.now().minusYears(1), LocalDate.now().minusDays(1), new BigDecimal("99.90"), PolicyStatus.LAPSED));
    }

    public Optional<Policy> findById(String id) {
        return Optional.ofNullable(policies.get(id));
    }

    public List<Policy> findAll() {
        return List.copyOf(policies.values());
    }

    public Policy save(Policy policy) {
        policies.put(policy.id(), policy);

        return policy;
    }
}
