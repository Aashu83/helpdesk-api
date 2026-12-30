package com.helpdesk.helpdesk_api.comment;

import com.helpdesk.helpdesk_api.comment.dto.CommentResponse;
import com.helpdesk.helpdesk_api.comment.dto.CreateCommentRequest;
import com.helpdesk.helpdesk_api.common.ResourceNotFoundException;
import com.helpdesk.helpdesk_api.ticket.Ticket;
import com.helpdesk.helpdesk_api.ticket.TicketRepository;
import com.helpdesk.helpdesk_api.user.User;
import com.helpdesk.helpdesk_api.user.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CommentService {

    private final CommentRepository commentRepository;
    private final TicketRepository ticketRepository;
    private final UserRepository userRepository;

    public CommentService(CommentRepository commentRepository,
                          TicketRepository ticketRepository,
                          UserRepository userRepository) {
        this.commentRepository = commentRepository;
        this.ticketRepository = ticketRepository;
        this.userRepository = userRepository;
    }

    @Transactional
    public CommentResponse add(Long ticketId, CreateCommentRequest request) {
        Ticket ticket = findTicket(ticketId);
        User author = userRepository.findById(request.authorId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "User " + request.authorId() + " not found"));

        Comment saved = commentRepository.save(
                new Comment(ticket, author, request.body().trim()));
        return CommentResponse.from(saved);
    }

    @Transactional(readOnly = true)
    public List<CommentResponse> list(Long ticketId) {
        findTicket(ticketId);   // 404 if the ticket doesn't exist or is soft-deleted
        return commentRepository.findByTicketIdOrderByCreatedAtAsc(ticketId)
                .stream().map(CommentResponse::from).toList();
    }

    private Ticket findTicket(Long id) {
        return ticketRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Ticket " + id + " not found"));
    }
}