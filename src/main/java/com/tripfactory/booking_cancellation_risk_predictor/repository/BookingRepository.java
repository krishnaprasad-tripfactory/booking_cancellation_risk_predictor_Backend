package com.tripfactory.booking_cancellation_risk_predictor.repository;

import com.tripfactory.booking_cancellation_risk_predictor.model.Booking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface BookingRepository extends JpaRepository<Booking,Long> {
    Optional<Booking> getBookingsById(Long bookingId);

}
