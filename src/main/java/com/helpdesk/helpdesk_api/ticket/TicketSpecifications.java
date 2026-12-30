package com.helpdesk.helpdesk_api.ticket;

import org.springframework.data.jpa.domain.Specification;

public final class TicketSpecifications {

    private TicketSpecifications() { }

    public static Specification<Ticket> filter(TicketStatus status,
                                               TicketPriority priority,
                                               Long assigneeId,
                                               Long customerId) {
        Specification<Ticket> spec = (root, query, cb) -> cb.conjunction();   // "no condition"

        if (status != null) {
            spec = spec.and((root, query, cb) -> cb.equal(root.get("status"), status));
        }
        if (priority != null) {
            spec = spec.and((root, query, cb) -> cb.equal(root.get("priority"), priority));
        }
        if (assigneeId != null) {
            spec = spec.and((root, query, cb) ->
                    cb.equal(root.get("assignee").get("id"), assigneeId));
        }
        if (customerId != null) {
            spec = spec.and((root, query, cb) ->
                    cb.equal(root.get("customer").get("id"), customerId));
        }
        return spec;
    }
}