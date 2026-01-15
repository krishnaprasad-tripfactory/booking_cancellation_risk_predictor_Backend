package com.tripfactory.booking_cancellation_risk_predictor.repository;

import com.tripfactory.booking_cancellation_risk_predictor.model.Payment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PaymentRepository extends JpaRepository<Payment,Long> {

    Optional<Payment> findByBookingId(Long bookingId);
}
