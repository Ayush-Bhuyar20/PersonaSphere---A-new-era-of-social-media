package com.personasphere.server.services;

import com.personasphere.server.dto.post.CreatePostRequest;
import com.personasphere.server.dto.post.PostResponse;
import com.personasphere.server.models.Community;
import com.personasphere.server.models.Post;
import com.personasphere.server.models.User;
import com.personasphere.server.repositories.CommunityRepository;
import com.personasphere.server.repositories.PostRepository;
import com.personasphere.server.repositories.UserRepository;

import jakarta.persistence.EntityNotFoundException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.stream.Collectors;
import java.util.List;

@Service
public class PostServiceImpl implements PostService {

    private final PostRepository postRepository;
    private final UserRepository userRepository;
    private final CommunityRepository communityRepository;

    @Autowired
    public PostServiceImpl(PostRepository postRepository, UserRepository userRepository,
            CommunityRepository communityRepository) {
        this.postRepository = postRepository;
        this.userRepository = userRepository;
        this.communityRepository = communityRepository;
    }

    @Override
    public Post createPost(CreatePostRequest request, String authorEmail) {
        // 1. Find the author by their email (from the JWT)
        User author = userRepository.findByEmail(authorEmail)
                .orElseThrow(() -> new UsernameNotFoundException("User not found with email: " + authorEmail));

        // 2. Find the community by its ID
        Community community = communityRepository.findById(request.getCommunityId())
                .orElseThrow(
                        () -> new IllegalArgumentException("Community not found with ID: " + request.getCommunityId()));

        // 3. Create the new Post object
        Post newPost = new Post();
        newPost.setTitle(request.getTitle());
        newPost.setContent(request.getContent());
        newPost.setImageUrl(request.getImageUrl());
        newPost.setAuthor(author);
        newPost.setCommunity(community);
        newPost.setAnonymous(false); // TODO: We can add this to the request later
        newPost.setCreatedAt(LocalDateTime.now());

        // 4. Save the post to the database and return it
        return postRepository.save(newPost);
    }

    @Override
    public List<PostResponse> getAllPosts() {
        return postRepository.findAll().stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    private PostResponse convertToDto(Post post) {
        PostResponse postResponse = new PostResponse();
        postResponse.setId(post.getId());
        postResponse.setTitle(post.getTitle());
        postResponse.setContent(post.getContent());
        postResponse.setImageUrl(post.getImageUrl());
        postResponse.setCreatedAt(post.getCreatedAt());
        postResponse.setLikeCount(post.getLikeCount());
        postResponse.setCommentCount(post.getCommentCount());
        PostResponse.AuthorDto authorDto = new PostResponse.AuthorDto();
        authorDto.setId(post.getAuthor().getId());
        authorDto.setUsername(post.getAuthor().getUsername());
        postResponse.setAuthor(authorDto);

        PostResponse.CommunityDto communityDto = new PostResponse.CommunityDto();
        communityDto.setId(post.getCommunity().getId());
        communityDto.setName(post.getCommunity().getName());
        postResponse.setCommunity(communityDto);

        return postResponse;
    }

    public void likePost(Long postId) {
        Post post = postRepository.findById(postId)
                .orElseThrow(() -> new EntityNotFoundException("Post not found with id: " + postId));

        post.setLikeCount(post.getLikeCount() + 1); // Increment the like count
        postRepository.save(post);
    }
}