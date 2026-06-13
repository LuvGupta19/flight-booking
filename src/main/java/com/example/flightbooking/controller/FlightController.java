package com.example.flightbooking.controller;

import com.example.flightbooking.dto.CreateFlightRequest;
import com.example.flightbooking.dto.FlightResponse;
import com.example.flightbooking.model.Flight;
import com.example.flightbooking.service.FlightService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/flights")
public class FlightController {

    private final FlightService flightService;

    public FlightController(FlightService flightService) {
        this.flightService = flightService;
    }

    /**
     * POST /flights
     * Registers a new flight.
     */
    @PostMapping
    public ResponseEntity<FlightResponse> createFlight(@Valid @RequestBody CreateFlightRequest request) {
        Flight flight = flightService.createFlight(request.getFlightNumber(), request.getTotalSeats());
        return ResponseEntity.status(HttpStatus.CREATED).body(new FlightResponse(flight));
    }

    /**
     * GET /flights/{flightNumber}
     * Returns current seat availability for a flight.
     */
    @GetMapping("/{flightNumber}")
    public ResponseEntity<FlightResponse> getFlight(@PathVariable String flightNumber) {
        Flight flight = flightService.getFlight(flightNumber);
        return ResponseEntity.ok(new FlightResponse(flight));
    }
}
