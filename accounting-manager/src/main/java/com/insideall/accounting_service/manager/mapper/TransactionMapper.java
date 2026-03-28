package com.insideall.accounting_service.manager.mapper;

import com.insideall.accounting_service.domain.Transaction;
import com.insideall.accounting_service.entity.TransactionEntity;
import org.springframework.stereotype.Component;

/**
 * Maps between the domain model {@link Transaction} and the JPA entity {@link TransactionEntity}.
 * Keeps mapping logic centralised and out of both the manager and the repository.
 */
@Component
public class TransactionMapper {

    public Transaction toDomain(TransactionEntity entity) {
        return new Transaction(
                entity.getId(),
                entity.getReferenceId(),
                entity.getType(),
                entity.getAmount(),
                entity.getCurrency(),
                entity.getDescription(),
                entity.getCreatedAt()
        );
    }

    public TransactionEntity toEntity(Transaction domain) {
        return TransactionEntity.builder()
                .referenceId(domain.referenceId())
                .type(domain.type())
                .amount(domain.amount())
                .currency(domain.currency())
                .description(domain.description())
                .build();
    }
}
