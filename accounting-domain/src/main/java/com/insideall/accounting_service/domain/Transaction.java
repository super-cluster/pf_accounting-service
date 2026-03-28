package com.insideall.accounting_service.domain;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Pure domain model representing a financial transaction.
 * Intentionally framework-agnostic — no JPA, Spring, or Lombok annotations.
 */
public record Transaction(
        Long id,
        String referenceId,
        String type,
        BigDecimal amount,
        String currency,
        String description,
        LocalDateTime createdAt
) {
}
