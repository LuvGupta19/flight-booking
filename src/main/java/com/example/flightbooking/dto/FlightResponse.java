package com.example.flightbooking.dto;

import com.example.flightbooking.model.Flight;

public class FlightResponse {

    private String flightNumber;
    private int totalSeats;
    private int availableSeats;

    public FlightResponse(Flight flight) {
        this.flightNumber = flight.getFlightNumber();
        this.totalSeats = flight.getTotalSeats();
        this.availableSeats = flight.getAvailableSeats();
    }

    public String getFlightNumber() {
        return flightNumber;
    }

    public int getTotalSeats() {
        return totalSeats;
    }

    public int getAvailableSeats() {
        return availableSeats;
    }
}
