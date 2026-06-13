package com.example.flightbooking.service;

import com.example.flightbooking.exception.BookingNotFoundException;
import com.example.flightbooking.exception.FlightAlreadyExistsException;
import com.example.flightbooking.exception.FlightNotFoundException;
import com.example.flightbooking.exception.NoSeatsAvailableException;
import com.example.flightbooking.model.Booking;
import com.example.flightbooking.model.Flight;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class FlightService {

    // flightNumber -> Flight
    private final Map<String, Flight> flights = new ConcurrentHashMap<>();

    /**
     * Registers a new flight with the given number of seats.
     */
    public Flight createFlight(String flightNumber, int totalSeats) {
        String normalised = flightNumber.toUpperCase().trim();
        if (flights.containsKey(normalised)) {
            throw new FlightAlreadyExistsException(normalised);
        }
        Flight flight = new Flight(normalised, totalSeats);
        flights.put(normalised, flight);
        return flight;
    }

    /**
     * Returns a registered flight or throws if unknown.
     */
    public Flight getFlight(String flightNumber) {
        Flight flight = flights.get(flightNumber.toUpperCase().trim());
        if (flight == null) {
            throw new FlightNotFoundException(flightNumber);
        }
        return flight;
    }

    /**
     * Books one seat on the given flight for a passenger.
     * Throws if the flight is full (no overbooking).
     */
    public Booking createBooking(String flightNumber, String passengerName, String passengerEmail) {
        Flight flight = getFlight(flightNumber);

        boolean reserved = flight.reserveSeat();
        if (!reserved) {
            throw new NoSeatsAvailableException(flightNumber);
        }

        String bookingId = UUID.randomUUID().toString();
        Booking booking = new Booking(bookingId, flight.getFlightNumber(), passengerName, passengerEmail);
        flight.getBookings().put(bookingId, booking);
        return booking;
    }

    /**
     * Cancels an existing booking, freeing the seat.
     */
    public void cancelBooking(String flightNumber, String bookingId) {
        Flight flight = getFlight(flightNumber);

        Booking removed = flight.getBookings().remove(bookingId);
        if (removed == null) {
            throw new BookingNotFoundException(bookingId);
        }
        flight.releaseSeat();
    }
}
