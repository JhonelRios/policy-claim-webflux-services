package com.jhonel.claimservice.domain;

import java.math.BigDecimal;

public record Claim(
        String id,
        String policyId,
        BigDecimal amount,
        ClaimStatus status
) {
}
