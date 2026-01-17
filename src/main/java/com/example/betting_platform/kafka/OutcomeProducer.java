package com.example.betting_platform.kafka;

import com.example.betting_platform.domain.EventOutcome;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
public class OutcomeProducer {
    private final KafkaTemplate<String, EventOutcome> kafkaTemplate;

    public OutcomeProducer(KafkaTemplate<String, EventOutcome> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void send(EventOutcome outcome) {
        kafkaTemplate.send("event-outcome-topic", outcome.getEventId(), outcome);
    }
}
