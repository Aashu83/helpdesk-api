package com.helpdesk.helpdesk_api.user.dto;

import com.helpdesk.helpdesk_api.user.Role;
import com.helpdesk.helpdesk_api.user.User;
import java.time.Instant;

public record UserResponse(Long id, String name, String email, Role role, Instant createdAt) {

    public static UserResponse from(User user) {
        return new UserResponse(user.getId(), user.getName(), user.getEmail(),
                user.getRole(), user.getCreatedAt());
    }
}