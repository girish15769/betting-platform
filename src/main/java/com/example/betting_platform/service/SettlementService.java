package com.example.betting_platform.service;

import com.example.betting_platform.domain.Bet;
import com.example.betting_platform.domain.BetSettlement;
import com.example.betting_platform.domain.EventOutcome;
import com.example.betting_platform.repository.BetRepository;
import com.example.betting_platform.rocketMq.SettlementProducer;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SettlementService {
    private final BetRepository betRepository;
    private final SettlementProducer settlementProducer;

    public SettlementService(BetRepository betRepository,
                             SettlementProducer settlementProducer) {
        this.betRepository = betRepository;
        this.settlementProducer = settlementProducer;
    }

    public void processOutcome(EventOutcome outcome) {
        List<Bet> bets = betRepository.findByEventId(outcome.getEventId());

        for (Bet bet : bets) {
            boolean won = bet.getEventWinnerId().equals(outcome.getEventWinnerId());
            double payout = won ? bet.getAmount() * 2 : 0;

            BetSettlement settlement = new BetSettlement();
            settlement.setBetId(bet.getBetId());
            settlement.setStatus(won ? "WON" : "LOST");
            settlement.setPayout(payout);

            settlementProducer.publish(settlement);
        }
    }
}
