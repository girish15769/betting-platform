package com.example.betting_platform.domain;

public class Bet {
    private String betId;
    private String eventId;
    private double amount;
    private String predictedResult;

    public Bet(String betId, String eventId, double amount, String predictedResult) {
        this.betId = betId;
        this.eventId = eventId;
        this.amount = amount;
        this.predictedResult = predictedResult;
    }

    public String getBetId() {
        return betId;
    }

    public void setBetId(String betId) {
        this.betId = betId;
    }

    public String getEventId() {
        return eventId;
    }

    public void setEventId(String eventId) {
        this.eventId = eventId;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String getPredictedResult() {
        return predictedResult;
    }

    public void setPredictedResult(String predictedResult) {
        this.predictedResult = predictedResult;
    }
}
