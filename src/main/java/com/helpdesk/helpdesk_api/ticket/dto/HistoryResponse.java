package com.helpdesk.helpdesk_api.ticket.dto;

import com.helpdesk.helpdesk_api.ticket.TicketStatus;
import com.helpdesk.helpdesk_api.ticket.TicketStatusHistory;

import java.time.Instant;

public record HistoryResponse(TicketStatus oldStatus, TicketStatus newStatus,
                              Long changedBy, Instant changedAt) {

    public static HistoryResponse from(TicketStatusHistory h) {
        return new HistoryResponse(h.getOldStatus(), h.getNewStatus(),
                h.getChangedBy().getId(), h.getChangedAt());
    }
}