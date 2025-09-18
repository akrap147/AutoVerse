package com.autoverse.autoverse_api.post.presentation;

import com.autoverse.autoverse_api.post.application.PostCreateCommand;
import com.autoverse.autoverse_api.post.application.PostCreateResult;
import com.autoverse.autoverse_api.post.application.PostService;
import com.autoverse.autoverse_api.post.presentation.dto.PostCreateRequest;
import com.autoverse.autoverse_api.post.presentation.dto.PostCreateResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/posts")
@RequiredArgsConstructor
public class PostController {

    private final PostService postService;

    @PostMapping
    public ResponseEntity<PostCreateResponse> create(@RequestBody PostCreateRequest request) {
        PostCreateCommand command = new PostCreateCommand(request.authorId(), request.content());
        PostCreateResult result = postService.create(command);
        return ResponseEntity.status(HttpStatus.CREATED).body(PostCreateResponse.from(result));
    }
}
