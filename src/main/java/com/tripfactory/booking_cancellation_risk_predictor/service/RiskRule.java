package com.tripfactory.booking_cancellation_risk_predictor.service;

import com.tripfactory.booking_cancellation_risk_predictor.model.Booking;
import com.tripfactory.booking_cancellation_risk_predictor.model.Payment;
import com.tripfactory.booking_cancellation_risk_predictor.model.PaymentStatus;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

@Component
public class RiskRule {

    public int calculateScore(Booking booking, Payment payment) {

        int score = 0;

        if (payment != null) {
            if (payment.getStatus() == PaymentStatus.PENDING) {
                score += 30;
            }

            if (payment.getStatus() == PaymentStatus.FAILURE) {
                score += 40;
            }

            if (payment.getRetryCount() >= 2) {
                score += 20;
            }
        }

        if (booking != null && booking.getCheckIn() != null) {
            long daysToTravel =
                    ChronoUnit.DAYS.between(LocalDate.now(), booking.getCheckIn());

            if (daysToTravel <= 1) {
                score += 30;
            } else if (daysToTravel <= 3) {
                score += 20;
            } else if (daysToTravel <= 7) {
                score += 10;
            }
        }

        if (score > 100) {
            score = 100;
        }

        return score;
    }
}
