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
        betsByEvent.put("EVT1", List.of(new Bet("BET1","USR1", "EVT1", "EVTMAR1", "EVTWIN1",100),
                new Bet("BET2","USR2", "EVT1", "EVTMAR1", "EVTWIN2",50)));
    }

    public List<Bet> findByEventId(String eventId){
        return betsByEvent.getOrDefault(eventId,List.of());
    }
}
