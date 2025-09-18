package com.autoverse.autoverse_api.post.presentation.dto;

import com.autoverse.autoverse_api.post.application.PostCreateResult;

import java.time.LocalDateTime;

public record PostCreateResponse(Long id, Long authorId, String content, LocalDateTime createdAt) {
    public static PostCreateResponse from(PostCreateResult result) {
        return new PostCreateResponse(result.id(), result.authorId(), result.content(), result.createdAt());
    }
}
