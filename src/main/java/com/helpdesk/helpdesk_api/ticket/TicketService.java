package com.helpdesk.helpdesk_api.ticket;

import com.helpdesk.helpdesk_api.common.ResourceNotFoundException;
import com.helpdesk.helpdesk_api.ticket.dto.CreateTicketRequest;
import com.helpdesk.helpdesk_api.ticket.dto.TicketResponse;
import com.helpdesk.helpdesk_api.user.User;
import com.helpdesk.helpdesk_api.user.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class TicketService {

    private final TicketRepository ticketRepository;
    private final UserRepository userRepository;

    public TicketService(TicketRepository ticketRepository, UserRepository userRepository) {
        this.ticketRepository = ticketRepository;
        this.userRepository = userRepository;
    }

    @Transactional
    public TicketResponse create(CreateTicketRequest request) {
        User customer = userRepository.findById(request.customerId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "User " + request.customerId() + " not found"));

        Ticket ticket = new Ticket(
                request.title().trim(),
                request.description().trim(),
                customer);

        return TicketResponse.from(ticketRepository.save(ticket));
    }

    @Transactional(readOnly = true)
    public TicketResponse get(Long id) {
        Ticket ticket = ticketRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Ticket " + id + " not found"));
        return TicketResponse.from(ticket);
    }
}