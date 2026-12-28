package com.helpdesk.helpdesk_api.ticket.dto;

import com.helpdesk.helpdesk_api.ticket.Ticket;
import com.helpdesk.helpdesk_api.ticket.TicketPriority;
import com.helpdesk.helpdesk_api.ticket.TicketStatus;

import java.time.Instant;

public record TicketResponse(
        Long id,
        String title,
        String description,
        TicketStatus status,
        TicketPriority priority,
        String category,
        Long customerId,
        Long assigneeId,
        Instant createdAt,
        Instant updatedAt
) {
    public static TicketResponse from(Ticket t) {
        return new TicketResponse(
                t.getId(), t.getTitle(), t.getDescription(),
                t.getStatus(), t.getPriority(), t.getCategory(),
                t.getCustomer().getId(),
                t.getAssignee() == null ? null : t.getAssignee().getId(),
                t.getCreatedAt(), t.getUpdatedAt());
    }
}