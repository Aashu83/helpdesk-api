package com.helpdesk.helpdesk_api.ticket;

import com.helpdesk.helpdesk_api.ticket.dto.AssignRequest;
import com.helpdesk.helpdesk_api.ticket.dto.ChangeStatusRequest;
import com.helpdesk.helpdesk_api.ticket.dto.CreateTicketRequest;
import com.helpdesk.helpdesk_api.ticket.dto.HistoryResponse;
import com.helpdesk.helpdesk_api.ticket.dto.TicketResponse;
import com.helpdesk.helpdesk_api.common.PageResponse;
import com.helpdesk.helpdesk_api.ticket.dto.TicketSummaryResponse;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;


import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/tickets")
public class TicketController {

    private final TicketService ticketService;

    public TicketController(TicketService ticketService) {
        this.ticketService = ticketService;
    }

    @PostMapping
    public ResponseEntity<TicketResponse> create(@Valid @RequestBody CreateTicketRequest request) {
        TicketResponse created = ticketService.create(request);
        return ResponseEntity.created(URI.create("/api/tickets/" + created.id())).body(created);
    }

    @GetMapping("/{id}")
    public TicketResponse get(@PathVariable Long id) {
        return ticketService.get(id);
    }

    @PatchMapping("/{id}/assignee")
    public TicketResponse assign(@PathVariable Long id,
                                 @Valid @RequestBody AssignRequest request) {
        return ticketService.assign(id, request);
    }

    @PatchMapping("/{id}/status")
    public TicketResponse changeStatus(@PathVariable Long id,
                                       @Valid @RequestBody ChangeStatusRequest request) {
        return ticketService.changeStatus(id, request);
    }

    @GetMapping("/{id}/history")
    public List<HistoryResponse> history(@PathVariable Long id) {
        return ticketService.history(id);
    }

        @GetMapping
    public PageResponse<TicketSummaryResponse> list(
            @RequestParam(required = false) TicketStatus status,
            @RequestParam(required = false) TicketPriority priority,
            @RequestParam(required = false) Long assigneeId,
            @RequestParam(required = false) Long customerId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        return ticketService.list(status, priority, assigneeId, customerId, page, size);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        ticketService.delete(id);
    }
}