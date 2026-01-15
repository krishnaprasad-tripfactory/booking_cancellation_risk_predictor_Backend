package com.tripfactory.booking_cancellation_risk_predictor.model;

import lombok.Data;
import lombok.Getter;
import lombok.RequiredArgsConstructor;


@RequiredArgsConstructor
public enum RiskLevel {
    LOW(0), MEDIUM(1), HIGH(2);

    private final int code;
    public static RiskLevel fromScore(int score){
        if(score > 70) return HIGH;
        else if(score > 40) return MEDIUM;
        else return LOW;
    }

    public int getCode() {
    return code;
    }
}
