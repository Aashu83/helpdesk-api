package com.helpdesk.helpdesk_api.comment.dto;

import com.helpdesk.helpdesk_api.comment.Comment;

import java.time.Instant;

public record CommentResponse(Long id, Long ticketId, Long authorId,
                              String body, Instant createdAt) {

    public static CommentResponse from(Comment c) {
        return new CommentResponse(c.getId(), c.getTicket().getId(),
                c.getAuthor().getId(), c.getBody(), c.getCreatedAt());
    }
}