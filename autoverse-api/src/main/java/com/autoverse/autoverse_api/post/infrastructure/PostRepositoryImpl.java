package com.autoverse.autoverse_api.post.infrastructure;

import com.autoverse.autoverse_api.post.domain.Post;
import com.autoverse.autoverse_api.post.domain.PostRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class PostRepositoryImpl implements PostRepository {

    private final PostJpaRepository postJpaRepository;

    @Override
    public Post save(Post post) {
        PostEntity entity = PostEntity.builder()
                .authorId(post.getAuthorId())
                .content(post.getContent())
                .createdAt(post.getCreatedAt())
                .build();

        PostEntity saved = postJpaRepository.save(entity);
        return Post.of(saved.getId(), saved.getAuthorId(), saved.getContent(), saved.getCreatedAt());
    }
}
