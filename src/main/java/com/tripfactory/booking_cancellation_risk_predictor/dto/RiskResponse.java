package com.tripfactory.booking_cancellation_risk_predictor.dto;

public record RiskResponse (
    int score,
    String riskLevel,
    int riskCode
){}
