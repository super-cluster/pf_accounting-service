package com.insideall.accounting_service.manager;

import com.insideall.accounting_service.domain.Transaction;

import java.util.List;

/**
 * Contract for transaction business operations.
 * The web layer depends only on this interface — never on the implementation.
 */
public interface TransactionManager {

    List<Transaction> findAll();

    Transaction findById(Long id);

    Transaction save(Transaction domain);
}
