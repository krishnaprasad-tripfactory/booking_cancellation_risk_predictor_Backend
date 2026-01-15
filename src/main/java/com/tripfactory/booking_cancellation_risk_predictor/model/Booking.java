package com.tripfactory.booking_cancellation_risk_predictor.model;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "bookings")
public class Booking {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String destination;
    private LocalDate checkIn;
    private LocalDate checkOut;
    private int guests;
    private String image;
    private String description;
    private LocalDateTime createdAt;
}
