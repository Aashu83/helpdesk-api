package com.helpdesk.helpdesk_api.ticket.dto;

import com.helpdesk.helpdesk_api.ticket.TicketStatus;
import jakarta.validation.constraints.NotNull;

public record ChangeStatusRequest(
        @NotNull TicketStatus status,

        // TEMPORARY until Phase 4: who is making the change
        @NotNull Long changedBy
) { }