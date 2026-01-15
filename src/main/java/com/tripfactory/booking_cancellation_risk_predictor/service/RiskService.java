package com.tripfactory.booking_cancellation_risk_predictor.service;


import com.tripfactory.booking_cancellation_risk_predictor.dto.RiskResponse;
import com.tripfactory.booking_cancellation_risk_predictor.model.Booking;
import com.tripfactory.booking_cancellation_risk_predictor.model.Payment;
import com.tripfactory.booking_cancellation_risk_predictor.model.RiskLevel;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class RiskService {
    private final BookingService bookingService;
    private final PaymentService paymentService;
    private final RiskRule riskRule;

    public RiskResponse calculateRisk(Long bookingId){
        Booking booking = bookingService.getByBookingId(bookingId);
        Payment payment = paymentService.getByBookingId(bookingId);
        int score = riskRule.calculateScore(booking, payment);
        RiskLevel level = RiskLevel.fromScore(score);

        return new RiskResponse(
                score, level.name(), level.getCode()
        );
    }
}
