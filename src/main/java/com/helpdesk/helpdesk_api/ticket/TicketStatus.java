package com.helpdesk.helpdesk_api.ticket;

import java.util.Set;

public enum TicketStatus {
    OPEN, ASSIGNED, IN_PROGRESS, RESOLVED, CLOSED;

    public Set<TicketStatus> allowedNext() {
        return switch (this) {
            case OPEN        -> Set.of(ASSIGNED);
            case ASSIGNED    -> Set.of(IN_PROGRESS);
            case IN_PROGRESS -> Set.of(RESOLVED);
            case RESOLVED    -> Set.of(IN_PROGRESS, CLOSED);
            case CLOSED      -> Set.of();
        };
    }

    public boolean canMoveTo(TicketStatus next) {
        return allowedNext().contains(next);
    }
}