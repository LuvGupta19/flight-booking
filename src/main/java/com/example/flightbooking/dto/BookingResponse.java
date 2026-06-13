package com.example.flightbooking.dto;

import com.example.flightbooking.model.Booking;

import java.time.Instant;

public class BookingResponse {

    private String bookingId;
    private String flightNumber;
    private String passengerName;
    private String passengerEmail;
    private Instant createdAt;

    public BookingResponse(Booking booking) {
        this.bookingId = booking.getBookingId();
        this.flightNumber = booking.getFlightNumber();
        this.passengerName = booking.getPassengerName();
        this.passengerEmail = booking.getPassengerEmail();
        this.createdAt = booking.getCreatedAt();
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
