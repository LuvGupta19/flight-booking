package com.example.flightbooking.model;

import java.time.Instant;

public class Booking {

    private final String bookingId;
    private final String flightNumber;
    private final String passengerName;
    private final String passengerEmail;
    private final Instant createdAt;

    public Booking(String bookingId, String flightNumber, String passengerName, String passengerEmail) {
        this.bookingId = bookingId;
        this.flightNumber = flightNumber;
        this.passengerName = passengerName;
        this.passengerEmail = passengerEmail;
        this.createdAt = Instant.now();
    }

    public String getBookingId() {
        return bookingId;
    }

    public String getFlightNumber() {
        return flightNumber;
    }

    public String getPassengerName() {
        return passengerName;
    }

    public String getPassengerEmail() {
        return passengerEmail;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }
}
