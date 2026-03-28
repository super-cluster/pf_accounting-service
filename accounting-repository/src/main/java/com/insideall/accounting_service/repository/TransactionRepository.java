package com.insideall.accounting_service.repository;

import com.insideall.accounting_service.entity.TransactionEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Spring Data JPA repository for {@link TransactionEntity}.
 */
@Repository
public interface TransactionRepository extends JpaRepository<TransactionEntity, Long> {

    Optional<TransactionEntity> findByReferenceId(String referenceId);

    boolean existsByReferenceId(String referenceId);
}
