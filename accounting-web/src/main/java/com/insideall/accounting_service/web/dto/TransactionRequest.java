package com.insideall.accounting_service.web.dto;

import java.math.BigDecimal;

/**
 * HTTP request DTO for creating a transaction.
 */
public record TransactionRequest(
        String referenceId,
        String type,
        BigDecimal amount,
        String currency,
        String description
) {
}
