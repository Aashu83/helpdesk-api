package com.helpdesk.helpdesk_api.comment.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record CreateCommentRequest(
        @NotBlank @Size(max = 5000) String body,

        // TEMPORARY until Phase 4: who is writing the comment
        @NotNull Long authorId
) { }