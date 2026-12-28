package com.helpdesk.helpdesk_api.ticket.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record CreateTicketRequest(
        @NotBlank @Size(max = 200) String title,
        @NotBlank @Size(max = 5000) String description,

        // TEMPORARY: until login exists (Phase 4), the client says who it is.
        // Phase 4 deletes this field and uses the authenticated user instead.
        @NotNull Long customerId
) { }