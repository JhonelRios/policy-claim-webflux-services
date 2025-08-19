package com.jhonel.policyservice.domain;

import java.math.BigDecimal;
import java.time.LocalDate;

public record Policy (
    String id,
    String holderName,
    LocalDate startDate,
    LocalDate endDate,
    BigDecimal premium,
    PolicyStatus status
) {}
