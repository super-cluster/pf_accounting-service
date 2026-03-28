package com.insideall.accounting_service.entity;

import com.insideall.accounting_service.domain.TransactionStatus;
import com.insideall.accounting_service.domain.TransactionType;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

/**
 * JPA entity for persisting transactions to the database.
 */
@Getter
@Setter
@Entity
@Table(name = "transaction_record")
public class TransactionEntity extends BaseEntity {
    private String referenceId;

    @Enumerated(EnumType.STRING)
    @Column(name = "type", nullable = false)
    private TransactionType type;

    @Column(name = "amount", nullable = false, precision = 19, scale = 4)
    private BigDecimal amount;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "from_account_id")
    private AccountEntity fromAccount;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "to_account_id")
    private AccountEntity toAccount;

    @Enumerated(EnumType.STRING)
    private TransactionStatus transactionStatus;

    @Column(unique = true)
    private String idempotentKey;

}
