package com.tripfactory.booking_cancellation_risk_predictor.service;

import com.tripfactory.booking_cancellation_risk_predictor.model.Booking;
import com.tripfactory.booking_cancellation_risk_predictor.repository.BookingRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class BookingService {
    private final BookingRepository bookingRepository;

    public List<Booking> getAllBookings(){
        return bookingRepository.findAll();
    }

    public Booking getByBookingId(Long bookingId){
        return bookingRepository.getBookingsById(bookingId).orElse(null);
    }
    public Booking createBooking(Booking booking){
        booking.setCreatedAt(LocalDateTime.now());
        return bookingRepository.save(booking);
    }
}
