package com.example.flightbooking;

import com.example.flightbooking.exception.FlightAlreadyExistsException;
import com.example.flightbooking.exception.FlightNotFoundException;
import com.example.flightbooking.exception.NoSeatsAvailableException;
import com.example.flightbooking.model.Booking;
import com.example.flightbooking.model.Flight;
import com.example.flightbooking.service.FlightService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class FlightServiceTest {

    private FlightService flightService;

    @BeforeEach
    void setUp() {
        flightService = new FlightService();
    }

    @Test
    void createFlight_success() {
        Flight flight = flightService.createFlight("AA100", 150);
        assertEquals("AA100", flight.getFlightNumber());
        assertEquals(150, flight.getTotalSeats());
        assertEquals(150, flight.getAvailableSeats());
    }

    @Test
    void createFlight_normalisesFlightNumber() {
        Flight flight = flightService.createFlight("aa100", 50);
        assertEquals("AA100", flight.getFlightNumber());
    }

    @Test
    void createFlight_duplicateThrows() {
        flightService.createFlight("AA100", 150);
        assertThrows(FlightAlreadyExistsException.class, () -> flightService.createFlight("AA100", 50));
    }

    @Test
    void getFlight_unknownThrows() {
        assertThrows(FlightNotFoundException.class, () -> flightService.getFlight("UNKNOWN"));
    }

    @Test
    void createBooking_success() {
        flightService.createFlight("BA200", 2);
        Booking booking = flightService.createBooking("BA200", "Jane Doe", "jane@example.com");

        assertNotNull(booking.getBookingId());
        assertEquals("BA200", booking.getFlightNumber());
        assertEquals("Jane Doe", booking.getPassengerName());

        Flight flight = flightService.getFlight("BA200");
        assertEquals(1, flight.getAvailableSeats());
    }

    @Test
    void createBooking_noOverbooking() {
        flightService.createFlight("BA200", 1);
        flightService.createBooking("BA200", "Jane Doe", "jane@example.com");

        assertThrows(NoSeatsAvailableException.class,
                () -> flightService.createBooking("BA200", "John Doe", "john@example.com"));
    }

    @Test
    void cancelBooking_releasesSeat() {
        flightService.createFlight("LH300", 1);
        Booking booking = flightService.createBooking("LH300", "Max Mustermann", "max@example.com");
        assertEquals(0, flightService.getFlight("LH300").getAvailableSeats());

        flightService.cancelBooking("LH300", booking.getBookingId());
        assertEquals(1, flightService.getFlight("LH300").getAvailableSeats());
    }
}
