package com.autoverse.autoverse_api.post.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;



class PostTest {

    @Test
    void create_ShouldReturnPost_WhenAuthorAndContentValid() {
        Long authorId = 1L;
        String content = "first post";

        Post post = Post.create(authorId, content);

        assertAll(
                () -> assertNull(post.getId()),
                () -> assertEquals(authorId, post.getAuthorId()),
                () -> assertEquals(content, post.getContent()),
                () -> assertNotNull(post.getCreatedAt())
        );
    }

    @Test
    void create_ShouldThrowException_WhenContentBlank() {
        assertThrows(IllegalArgumentException.class, () -> Post.create(null, "유효"));
        assertThrows(IllegalArgumentException.class, () -> Post.create(1L, ""));
        assertThrows(IllegalArgumentException.class, () -> Post.create(1L, "   "));
    }
}
