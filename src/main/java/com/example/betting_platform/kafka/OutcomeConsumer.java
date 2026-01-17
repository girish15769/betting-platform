package com.example.betting_platform.kafka;

import com.example.betting_platform.domain.EventOutcome;
import com.example.betting_platform.service.SettlementService;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class OutcomeConsumer {

    private final SettlementService settlementService;

    public OutcomeConsumer(SettlementService settlementService) {
        this.settlementService = settlementService;
    }

    @KafkaListener(topics = "event-outcome-topic", groupId = "betting-group")
    public void consume(EventOutcome outcome){
        settlementService.processOutcome(outcome);
    }
}
