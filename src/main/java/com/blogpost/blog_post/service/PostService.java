package com.blogpost.blog_post.service;

import com.blogpost.blog_post.dto.request.CreatePostRequest;
import com.blogpost.blog_post.dto.request.UpdatePostRequest;
import com.blogpost.blog_post.dto.response.PostResponse;
import com.blogpost.blog_post.entity.Post;
import com.blogpost.blog_post.repository.PostRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class PostService {

    private final PostRepository postRepository;

    @Autowired
    public PostService(PostRepository postRepository) {
        this.postRepository = postRepository;
    }

    public List<PostResponse> getAllPosts() {
        return postRepository.findAll().stream().map(PostResponse::new).toList();
    }

    public PostResponse getPost(Long id) {
        Optional<Post> optionalPost = postRepository.findById(id);
        if (optionalPost.isEmpty()) {
            return null;
        }
        return new PostResponse(optionalPost.get());
    }

    public PostResponse createPost(CreatePostRequest createPostRequest, Authentication authentication) {
        Post post = new Post();
        post.setContent(createPostRequest.getContent());
        post.setAuthorId(Long.valueOf(authentication.getName()));
        post = postRepository.save(post);
        return new PostResponse(post);
    }

    public PostResponse updatePost(Long id, UpdatePostRequest updatePostRequest, Authentication authentication) {
        Optional<Post> optionalPost = postRepository.findByIdAndAuthorId(id, Long.valueOf(authentication.getName()));
        if (optionalPost.isEmpty()) {
            return null;
        }
        Post post = optionalPost.get();
        post.setContent(updatePostRequest.getContent());
        post = postRepository.save(post);
        return new PostResponse(post);
    }

    @Transactional
    public long deletePost(Long id, Authentication authentication) {
        return postRepository.deleteByIdAndAuthorId(id, Long.valueOf(authentication.getName()));
    }

}
