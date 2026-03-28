package com.insideall.accounting_service.kafka.consumer;

import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

/**
 * Consumes transaction events from Kafka topics.
 */
@Slf4j
@Component
public class TransactionConsumer {

    private static final String TOPIC = "accounting.transactions";

    /**
     * TODO: Deserialise payload and delegate to manager for processing.
     */
    @KafkaListener(topics = TOPIC, groupId = "${spring.kafka.consumer.group-id:accounting-service-group}")
    public void consume(String message) {
        log.info("Received Kafka message from topic={}: {}", TOPIC, message);
        // TODO: deserialise and handle
    }
}
