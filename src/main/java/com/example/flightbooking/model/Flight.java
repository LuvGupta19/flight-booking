package com.example.flightbooking.model;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

public class Flight {

    private final String flightNumber;
    private final int totalSeats;
    private final AtomicInteger availableSeats;
    // bookingId -> Booking
    private final Map<String, Booking> bookings = new ConcurrentHashMap<>();

    public Flight(String flightNumber, int totalSeats) {
        this.flightNumber = flightNumber;
        this.totalSeats = totalSeats;
        this.availableSeats = new AtomicInteger(totalSeats);
    }

    public String getFlightNumber() {
        return flightNumber;
    }

    public int getTotalSeats() {
        return totalSeats;
    }

    public int getAvailableSeats() {
        return availableSeats.get();
    }

    public Map<String, Booking> getBookings() {
        return bookings;
    }

    /**
     * Thread-safe seat reservation.
     * Returns true if a seat was successfully reserved, false if no seats available.
     */
    public boolean reserveSeat() {
        int current;
        do {
            current = availableSeats.get();
            if (current <= 0) return false;
        } while (!availableSeats.compareAndSet(current, current - 1));
        return true;
    }

    /**
     * Releases a previously reserved seat.
     */
    public void releaseSeat() {
        availableSeats.incrementAndGet();
    }
}
