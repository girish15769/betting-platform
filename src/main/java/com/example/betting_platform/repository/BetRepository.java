package com.example.betting_platform.repository;

import com.example.betting_platform.domain.Bet;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Repository
public class BetRepository {

    private final Map<String, List<Bet>> betsByEvent = new HashMap<>();

    public BetRepository() {
        betsByEvent.put("EVT1", List.of(new Bet("BET1","EVT1", 100, "WIN"),
                (new Bet("BET2", "EVT1", 50, "LOSE"))));
    }

    public List<Bet> findByEventId(String eventId){
        return betsByEvent.getOrDefault(eventId,List.of());
    }
}
