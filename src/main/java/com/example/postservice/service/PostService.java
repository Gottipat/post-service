package com.example.postservice.service;

import com.example.postservice.client.UserClient;
import com.example.postservice.dto.CreatePostRequest;
import com.example.postservice.dto.PostResponse;
import com.example.postservice.entity.Post;
import com.example.postservice.repository.PostRepository;
import org.springframework.stereotype.Service;

@Service
public class PostService {

    private final PostRepository postRepository;
    private final UserClient userClient;

    public PostService(PostRepository postRepository, UserClient userClient) {
        this.postRepository = postRepository;
        this.userClient = userClient;
    }

    public PostResponse createPost(CreatePostRequest request) {
        UserClient.UserDetails author = userClient.getUserByEmail(request.authorEmail());

        Post post = new Post(request.title(), request.content(), author.id());
        Post savedPost = postRepository.save(post);

        return new PostResponse(
                savedPost.getId(),
                savedPost.getTitle(),
                savedPost.getContent(),
                savedPost.getAuthorId(),
                savedPost.getCreatedAt(),
                author.name()
        );
    }
}