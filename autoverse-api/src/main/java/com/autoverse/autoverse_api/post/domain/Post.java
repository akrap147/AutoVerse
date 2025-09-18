package com.autoverse.autoverse_api.post.domain;

import lombok.Getter;

import java.time.LocalDateTime;

@Getter
public class Post {
    private final Long id;
    private final Long authorId;
    private final String content;
    private final LocalDateTime createdAt;

    private Post(Long id, Long authorId, String content, LocalDateTime createdAt) {
        this.id = id;
        this.authorId = authorId;
        this.content = content;
        this.createdAt = createdAt;
    }

    public static Post create(Long authorId, String content) {
        validateAuthorId(authorId);
        validateContent(content);
        return new Post(null, authorId, content, LocalDateTime.now());
    }

    public static Post of(Long id, Long authorId, String content, LocalDateTime createdAt) {
        validateAuthorId(authorId);
        validateContent(content);
        return new Post(id, authorId, content, createdAt);
    }

    public Post withId(Long id) {
        return new Post(id, this.authorId, this.content, this.createdAt);
    }

    private static void validateAuthorId(Long authorId) {
        if (authorId == null) {
            throw new IllegalArgumentException("authorId must not be null");
        }
    }

    private static void validateContent(String content) {
        if (content == null || content.isBlank()) {
            throw new IllegalArgumentException("내용이 비어있지 않아야합니다.");
        }
    }
}
