package com.example.betting_platform.controller;

import com.example.betting_platform.domain.EventOutcome;
import com.example.betting_platform.kafka.OutcomeProducer;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/events")
public class EventController {
    private final OutcomeProducer outcomeProducer;

    public EventController(OutcomeProducer outcomeProducer) {
        this.outcomeProducer = outcomeProducer;
    }

    @PostMapping("/outcome")
    public ResponseEntity<String> publishOutcome(
            @RequestBody EventOutcome outcome) {

        outcomeProducer.send(outcome);
        return ResponseEntity.ok("Outcome published");
    }
}
