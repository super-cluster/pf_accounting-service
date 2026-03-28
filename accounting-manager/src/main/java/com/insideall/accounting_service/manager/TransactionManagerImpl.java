package com.insideall.accounting_service.manager;

import com.insideall.accounting_service.domain.Transaction;
import com.insideall.accounting_service.manager.mapper.TransactionMapper;
import com.insideall.accounting_service.repository.TransactionRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Default implementation of {@link TransactionManager}.
 * Orchestrates repository access and delegates mapping to {@link TransactionMapper}.
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class TransactionManagerImpl implements TransactionManager {

    private final TransactionRepository transactionRepository;
    private final TransactionMapper transactionMapper;

    @Override
    @Transactional(readOnly = true)
    public List<Transaction> findAll() {
        return transactionRepository.findAll()
                .stream()
                .map(transactionMapper::toDomain)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public Transaction findById(Long id) {
        return transactionRepository.findById(id)
                .map(transactionMapper::toDomain)
                .orElseThrow(() -> new IllegalArgumentException("Transaction not found: " + id));
    }

    @Override
    @Transactional
    public Transaction save(Transaction domain) {
        log.info("Saving transaction referenceId={}", domain.referenceId());
        return transactionMapper.toDomain(
                transactionRepository.save(transactionMapper.toEntity(domain))
        );
    }
}
