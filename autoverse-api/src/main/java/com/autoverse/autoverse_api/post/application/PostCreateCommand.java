package com.autoverse.autoverse_api.post.application;

public record PostCreateCommand(Long authorId, String content) {
    public PostCreateCommand {
        if (authorId == null) {
            throw new IllegalArgumentException("authorId must not be null");
        }
        if (content == null || content.isBlank()) {
            throw new IllegalArgumentException("content must not be blank");
        }
    }
}
