package com.helpdesk.helpdesk_api.ticket.dto;

import jakarta.validation.constraints.NotNull;

public record AssignRequest(
        @NotNull Long agentId,

        // TEMPORARY until Phase 4
        @NotNull Long changedBy
) { }