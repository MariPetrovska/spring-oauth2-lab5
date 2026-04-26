package com.example.demo.service;

import com.example.demo.model.City;
import com.example.demo.model.Flight;
import com.example.demo.repository.CityRepository;
import com.example.demo.repository.FlightRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FlightService {

    private final FlightRepository flightRepository;
    private final CityRepository cityRepository;

    public FlightService(FlightRepository flightRepository, CityRepository cityRepository) {
        this.flightRepository = flightRepository;
        this.cityRepository = cityRepository;
    }

    public List<Flight> getAllFlights() {
        return flightRepository.findAll();
    }

    public List<Flight> getFlightsByNumber(String flightNumber) {
        return flightRepository.findByFlightNumber(flightNumber);
    }

    public Flight createFlight(Flight flight) {

        Long departureCityId = flight.getDepartureCity().getCityId();
        Long arrivalCityId = flight.getArrivalCity().getCityId();

        City departureCity = cityRepository.findById(departureCityId)
                .orElseThrow(() -> new RuntimeException("Departure city not found"));

        City arrivalCity = cityRepository.findById(arrivalCityId)
                .orElseThrow(() -> new RuntimeException("Arrival city not found"));

        flight.setDepartureCity(departureCity);
        flight.setArrivalCity(arrivalCity);

        // 🔥 ОЦЕ ВАЖЛИВО
        flight.setCreatedAt(java.time.OffsetDateTime.now());

        return flightRepository.save(flight);
    }
}