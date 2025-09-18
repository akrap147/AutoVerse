package com.autoverse.autoverse_api.post.application;

import com.autoverse.autoverse_api.post.domain.Post;
import com.autoverse.autoverse_api.post.domain.PostRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class PostService {

    private final PostRepository postRepository;

    @Transactional
    public PostCreateResult create(PostCreateCommand command) {
        Post post = Post.create(command.authorId(), command.content());
        Post saved = postRepository.save(post);
        return new PostCreateResult(saved.getId(), saved.getAuthorId(), saved.getContent(), saved.getCreatedAt());
    }
}
