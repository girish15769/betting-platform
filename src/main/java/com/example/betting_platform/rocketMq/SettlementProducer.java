package com.example.betting_platform.rocketMq;

import com.example.betting_platform.domain.BetSettlement;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

@Component
public class SettlementProducer {

    private static final Logger logger = LoggerFactory.getLogger(SettlementProducer.class);
    Gson gson = new GsonBuilder().setPrettyPrinting().create();

//    private final RocketMQTemplate rocketMQTemplate;
//
//    public SettlementProducer(RocketMQTemplate rocketMQTemplate) {
//        this.rocketMQTemplate = rocketMQTemplate;
//    }

    public void publish(BetSettlement settlement) {
//        rocketMQTemplate.convertAndSend(
//                "bet-settlement-topic",
//                settlement
//        );
        logger.info("Settlement published: {}", gson.toJson(settlement));
    }
}
