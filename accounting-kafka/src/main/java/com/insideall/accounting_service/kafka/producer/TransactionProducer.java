package com.insideall.accounting_service.kafka.producer;

import com.insideall.accounting_service.domain.Transaction;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

/**
 * Publishes transaction domain events to Kafka topics.
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class TransactionProducer {

    private static final String TOPIC = "accounting.transactions";

    private final KafkaTemplate<String, String> kafkaTemplate;

    /**
     * Publishes a transaction event.
     * TODO: Replace String payload with a serialized domain event (e.g. JSON via Jackson).
     */
    public void publish(Transaction transaction) {
        String payload = transaction.referenceId(); // TODO: serialise to JSON
        log.info("Publishing transaction event to topic={} referenceId={}", TOPIC, transaction.referenceId());
        kafkaTemplate.send(TOPIC, transaction.referenceId(), payload);
    }
}
