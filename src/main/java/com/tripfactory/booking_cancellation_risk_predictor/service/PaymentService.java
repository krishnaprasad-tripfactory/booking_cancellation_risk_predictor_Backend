package com.tripfactory.booking_cancellation_risk_predictor.service;

import com.tripfactory.booking_cancellation_risk_predictor.model.Payment;
import com.tripfactory.booking_cancellation_risk_predictor.model.PaymentStatus;
import com.tripfactory.booking_cancellation_risk_predictor.repository.PaymentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@RequiredArgsConstructor
@Service
public class PaymentService {

    private final PaymentRepository paymentRepository;

    public Payment savePayment(Payment payment){
        payment.setUpdatedAt(LocalDateTime.now());
        return paymentRepository.save(payment);
    }

    public Payment getByBookingId(Long bookingId){
        return paymentRepository.findByBookingId(bookingId).orElse(null);
    }

    public Payment updatePaymentStatus(Long bookingId, int retryCount, PaymentStatus status) {

        Payment payment = paymentRepository.findByBookingId(bookingId)
                .orElseThrow(() -> new RuntimeException("Payment not found"));

        payment.setRetryCount(retryCount);
        payment.setStatus(status);
        payment.setUpdatedAt(LocalDateTime.now());

        return paymentRepository.save(payment);
    }



}
