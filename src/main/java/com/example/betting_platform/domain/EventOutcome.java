package com.example.betting_platform.domain;

public class EventOutcome {
    private String eventId;
    private String eventName;
    private String eventWinnerId;

    public String getEventId() {
        return eventId;
    }

    public void setEventId(String eventId) {
        this.eventId = eventId;
    }

    public String getEventWinnerId() {
        return eventWinnerId;
    }

    public void setEventWinnerId(String eventWinnerId) {
        this.eventWinnerId = eventWinnerId;
    }
}
