package com.autoverse.autoverse_api.post.application;

import com.autoverse.autoverse_api.post.domain.Post;
import com.autoverse.autoverse_api.post.domain.PostRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class PostServiceTest {

    @Mock
    private PostRepository postRepository;

    @InjectMocks
    private PostService postService;

    @Test
    @DisplayName("게시글 작성 요청이 성공하면 저장된 결과를 돌려준다")
    void create_ReturnsSavedPost() {
        // given
        Long authorId = 1L;
        String content = "첫 게시글";
        LocalDateTime createdAt = LocalDateTime.now();
        Post savedPost = Post.of(10L, authorId, content, createdAt);
        when(postRepository.save(any(Post.class))).thenReturn(savedPost);

        // when
        PostCreateResult result = postService.create(new PostCreateCommand(authorId, content));

        // then
        assertThat(result.id()).isEqualTo(10L);
        assertThat(result.authorId()).isEqualTo(authorId);
        assertThat(result.content()).isEqualTo(content);
        verify(postRepository).save(any(Post.class));
    }
}
