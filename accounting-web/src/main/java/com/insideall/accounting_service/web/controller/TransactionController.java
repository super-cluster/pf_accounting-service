package com.insideall.accounting_service.web.controller;

import com.insideall.accounting_service.domain.Transaction;
import com.insideall.accounting_service.manager.TransactionManager;
import com.insideall.accounting_service.web.dto.TransactionRequest;
import com.insideall.accounting_service.web.dto.TransactionResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST controller for transaction operations.
 * Delegates all business logic to {@link TransactionManager}.
 */
@RestController
@RequestMapping("/api/v1/transactions")
@RequiredArgsConstructor
public class TransactionController {

    private final TransactionManager transactionManager;

    @GetMapping
    public ResponseEntity<List<TransactionResponse>> getAll() {
        List<TransactionResponse> responses = transactionManager.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
        return ResponseEntity.ok(responses);
    }

    @GetMapping("/{id}")
    public ResponseEntity<TransactionResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(toResponse(transactionManager.findById(id)));
    }

    @PostMapping
    public ResponseEntity<TransactionResponse> create(@RequestBody TransactionRequest request) {
        Transaction domain = new Transaction(
                null,
                request.referenceId(),
                request.type(),
                request.amount(),
                request.currency(),
                request.description(),
                null
        );
        return ResponseEntity.ok(toResponse(transactionManager.save(domain)));
    }

    // ── Mapping helper ───────────────────────────────────────────────────────

    private TransactionResponse toResponse(Transaction t) {
        return new TransactionResponse(
                t.id(),
                t.referenceId(),
                t.type(),
                t.amount(),
                t.currency(),
                t.description(),
                t.createdAt()
        );
    }
}
