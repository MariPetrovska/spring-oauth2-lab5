package com.example.demo.controllers;

import com.example.demo.model.Flight;
import com.example.demo.service.FlightService;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.access.prepost.PreAuthorize;
import java.util.List;

@RestController
@RequestMapping("/flights")
public class FlightController {

    private final FlightService flightService;

    public FlightController(FlightService flightService) {
        this.flightService = flightService;
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN','USER')")
    public List<Flight> getAllFlights() {
        return flightService.getAllFlights();
    }

    @GetMapping("/{flightNumber}")
    @PreAuthorize("hasAnyRole('ADMIN','USER')")
    public List<Flight> getFlightsByNumber(@PathVariable String flightNumber) {
        return flightService.getFlightsByNumber(flightNumber);
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public Flight createFlight(@RequestBody Flight flight) {
        return flightService.createFlight(flight);
    }
}