package com.insideall.accounting_service.web.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * HTTP response DTO for a transaction.
 */
public record TransactionResponse(
        Long id,
        String referenceId,
        String type,
        BigDecimal amount,
        String currency,
        String description,
        LocalDateTime createdAt
) {
}
