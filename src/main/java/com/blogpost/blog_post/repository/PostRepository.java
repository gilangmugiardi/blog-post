package com.blogpost.blog_post.repository;

import com.blogpost.blog_post.entity.Post;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PostRepository extends JpaRepository<Post, Long> {

    Optional<Post>findByIdAndAuthorId(Long id, Long authorId);
    long deleteByIdAndAuthorId(Long id, Long authorId);

}
