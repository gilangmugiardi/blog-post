package com.blogpost.blog_post.controller;

import com.blogpost.blog_post.dto.request.CreatePostRequest;
import com.blogpost.blog_post.dto.request.UpdatePostRequest;
import com.blogpost.blog_post.dto.response.ApiResponse;
import com.blogpost.blog_post.dto.response.PostResponse;
import com.blogpost.blog_post.service.PostService;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.util.ObjectUtils;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class PostController {

    private final PostService postService;

    @Autowired
    public PostController(PostService postService) {
        this.postService = postService;
    }

    @GetMapping("/posts")
    @SecurityRequirement(name = "")
    public ResponseEntity<ApiResponse<List<PostResponse>>> getAllPosts() {
        return ResponseEntity.ok(ApiResponse.<List<PostResponse>>builder().success(true).message("All posts").data(postService.getAllPosts()).build());
    }

    @GetMapping("/posts/{id}")
    @SecurityRequirement(name = "")
    public ResponseEntity<ApiResponse<PostResponse>> getPost(@PathVariable Long id) {
        PostResponse postResponse = postService.getPost(id);
        if (postResponse == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ApiResponse.<PostResponse>builder().success(false).message("Post " + id + " is not found").build());
        }
        return ResponseEntity.ok(ApiResponse.<PostResponse>builder().success(true).message("Post " + id).data(postResponse).build());
    }

    @PostMapping("/posts")
    @SecurityRequirement(name = "jwtAuth")
    public ResponseEntity<ApiResponse<PostResponse>> createPost(@Valid @RequestBody CreatePostRequest createPostRequest, Authentication authentication) {
        PostResponse postResponse = postService.createPost(createPostRequest, authentication);
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.<PostResponse>builder().success(true).message("Post created").data(postResponse).build());
    }

    @PutMapping("/posts/{id}")
    @SecurityRequirement(name = "jwtAuth")
    public ResponseEntity<ApiResponse<PostResponse>> updatePost(@PathVariable Long id, @Valid @RequestBody UpdatePostRequest updatePostRequest, Authentication authentication) {
        PostResponse postResponse = postService.updatePost(id, updatePostRequest, authentication);
        if (ObjectUtils.isEmpty(postResponse)) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ApiResponse.<PostResponse>builder().success(false).message("Post " + id + " is not found").build());
        }
        return ResponseEntity.ok(ApiResponse.<PostResponse>builder().success(true).message("Post updated").data(postResponse).build());
    }

    @DeleteMapping("/posts/{id}")
    @SecurityRequirement(name = "jwtAuth")
    public ResponseEntity<ApiResponse<Void>> deletePost(@PathVariable Long id, Authentication authentication) {
        long deleted = postService.deletePost(id, authentication);
        if (deleted == 0) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ApiResponse.<Void>builder().success(false).message("Post " + id + " is not found").build());
        }
        return ResponseEntity.ok(ApiResponse.<Void>builder().success(true).message("Post deleted").build());
    }

}
