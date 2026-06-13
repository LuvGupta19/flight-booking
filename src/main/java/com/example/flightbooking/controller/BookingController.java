package com.example.flightbooking.controller;

import com.example.flightbooking.dto.BookingResponse;
import com.example.flightbooking.dto.CreateBookingRequest;
import com.example.flightbooking.model.Booking;
import com.example.flightbooking.service.FlightService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/flights/{flightNumber}/bookings")
public class BookingController {

    private final FlightService flightService;

    public BookingController(FlightService flightService) {
        this.flightService = flightService;
    }

    /**
     * POST /flights/{flightNumber}/bookings
     * Books a seat on the specified flight.
     * Returns 409 if no seats are available (no overbooking).
     */
    @PostMapping
    public ResponseEntity<BookingResponse> createBooking(
            @PathVariable String flightNumber,
            @Valid @RequestBody CreateBookingRequest request) {

        Booking booking = flightService.createBooking(
                flightNumber,
                request.getPassengerName(),
                request.getPassengerEmail()
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(new BookingResponse(booking));
    }

    /**
     * DELETE /flights/{flightNumber}/bookings/{bookingId}
     * Cancels a booking and frees the seat.
     */
    @DeleteMapping("/{bookingId}")
    public ResponseEntity<Void> cancelBooking(
            @PathVariable String flightNumber,
            @PathVariable String bookingId) {

        flightService.cancelBooking(flightNumber, bookingId);
        return ResponseEntity.noContent().build();
    }
}
