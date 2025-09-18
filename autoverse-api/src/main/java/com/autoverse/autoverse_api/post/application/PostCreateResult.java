package com.autoverse.autoverse_api.post.application;

import java.time.LocalDateTime;

public record PostCreateResult(Long id, Long authorId, String content, LocalDateTime createdAt) {
}
