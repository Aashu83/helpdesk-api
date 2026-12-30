package com.helpdesk.helpdesk_api.ticket;

import com.helpdesk.helpdesk_api.common.ResourceNotFoundException;
import com.helpdesk.helpdesk_api.ticket.dto.*;
import com.helpdesk.helpdesk_api.user.Role;
import com.helpdesk.helpdesk_api.user.User;
import com.helpdesk.helpdesk_api.user.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class TicketService {

    private final TicketRepository ticketRepository;
    private final TicketStatusHistoryRepository historyRepository;
    private final UserRepository userRepository;

    public TicketService(TicketRepository ticketRepository,
                         TicketStatusHistoryRepository historyRepository,
                         UserRepository userRepository) {
        this.ticketRepository = ticketRepository;
        this.historyRepository = historyRepository;
        this.userRepository = userRepository;
    }

    @Transactional
    public TicketResponse create(CreateTicketRequest request) {
        User customer = findUser(request.customerId());

        Ticket ticket = ticketRepository.save(new Ticket(
                request.title().trim(),
                request.description().trim(),
                customer));

        historyRepository.save(
                new TicketStatusHistory(ticket, null, TicketStatus.OPEN, customer));

        return TicketResponse.from(ticket);
    }

    @Transactional(readOnly = true)
    public TicketResponse get(Long id) {
        return TicketResponse.from(findTicket(id));
    }

    @Transactional
    public TicketResponse assign(Long ticketId, AssignRequest request) {
        Ticket ticket = findTicket(ticketId);
        User agent = findUser(request.agentId());
        User actor = findUser(request.changedBy());

        if (agent.getRole() != Role.AGENT) {
            throw new IllegalArgumentException("User " + agent.getId() + " is not an agent");
        }

        TicketStatus old = ticket.getStatus();
        ticket.changeStatus(TicketStatus.ASSIGNED);   // validates OPEN -> ASSIGNED
        ticket.assignTo(agent);

        historyRepository.save(new TicketStatusHistory(ticket, old, TicketStatus.ASSIGNED, actor));
        return TicketResponse.from(ticket);
    }

    @Transactional
    public TicketResponse changeStatus(Long ticketId, ChangeStatusRequest request) {
        Ticket ticket = findTicket(ticketId);
        User actor = findUser(request.changedBy());

        TicketStatus old = ticket.getStatus();
        ticket.changeStatus(request.status());        // throws if not allowed

        historyRepository.save(new TicketStatusHistory(ticket, old, request.status(), actor));
        return TicketResponse.from(ticket);
    }

    @Transactional(readOnly = true)
    public List<HistoryResponse> history(Long ticketId) {
        findTicket(ticketId);   // 404 if the ticket doesn't exist
        return historyRepository.findByTicketIdOrderByChangedAtAsc(ticketId)
                .stream().map(HistoryResponse::from).toList();
    }

    private Ticket findTicket(Long id) {
        return ticketRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Ticket " + id + " not found"));
    }

    private User findUser(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User " + id + " not found"));
    }
}