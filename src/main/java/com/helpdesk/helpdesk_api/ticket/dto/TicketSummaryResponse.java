package com.helpdesk.helpdesk_api.ticket.dto;

import com.helpdesk.helpdesk_api.ticket.Ticket;
import com.helpdesk.helpdesk_api.ticket.TicketPriority;
import com.helpdesk.helpdesk_api.ticket.TicketStatus;

import java.time.Instant;

public record TicketSummaryResponse(Long id, String title, TicketStatus status,
                                    TicketPriority priority, String customerName,
                                    String assigneeName, Instant createdAt) {

    public static TicketSummaryResponse from(Ticket t) {
        return new TicketSummaryResponse(
                t.getId(), t.getTitle(), t.getStatus(), t.getPriority(),
                t.getCustomer().getName(),
                t.getAssignee() == null ? null : t.getAssignee().getName(),
                t.getCreatedAt());
    }
}