package com.example.demo.service;

import com.example.demo.model.Flight;
import com.example.demo.model.Ticket;
import com.example.demo.model.UserProfile;
import com.example.demo.repository.FlightRepository;
import com.example.demo.repository.TicketRepository;
import com.example.demo.repository.UserProfileRepository;
import org.springframework.stereotype.Service;

import java.time.OffsetDateTime;
import java.util.List;

@Service
public class TicketService {

    private final TicketRepository ticketRepository;
    private final FlightRepository flightRepository;
    private final UserProfileRepository userProfileRepository;

    public TicketService(
            TicketRepository ticketRepository,
            FlightRepository flightRepository,
            UserProfileRepository userProfileRepository
    ) {
        this.ticketRepository = ticketRepository;
        this.flightRepository = flightRepository;
        this.userProfileRepository = userProfileRepository;
    }

    public List<Ticket> getAllTickets() {
        return ticketRepository.findAll();
    }

    public List<Ticket> getTicketsByUserId(Long userId) {
        return ticketRepository.findByUserProfileUserProfileId(userId);
    }

    public Ticket createTicket(Ticket ticket) {
        Long flightId = ticket.getFlight().getFlightId();
        Long userProfileId = ticket.getUserProfile().getUserProfileId();

        Flight flight = flightRepository.findById(flightId)
                .orElseThrow(() -> new RuntimeException("Flight not found"));

        UserProfile userProfile = userProfileRepository.findById(userProfileId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        ticket.setFlight(flight);
        ticket.setUserProfile(userProfile);
        ticket.setCreatedAt(OffsetDateTime.now());

        return ticketRepository.save(ticket);
    }
}