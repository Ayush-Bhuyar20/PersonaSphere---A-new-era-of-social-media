package com.personasphere.server.services;

import com.personasphere.server.models.Post;
import com.personasphere.server.models.PostLike;
import com.personasphere.server.models.User;
import com.personasphere.server.repositories.PostLikeRepository;
import com.personasphere.server.repositories.PostRepository;
import com.personasphere.server.repositories.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
public class PostLikeServiceImpl implements PostLikeService {

    private final PostLikeRepository postLikeRepository;
    private final UserRepository userRepository;
    private final PostRepository postRepository;

    public PostLikeServiceImpl(PostLikeRepository postLikeRepository, UserRepository userRepository, PostRepository postRepository) {
        this.postLikeRepository = postLikeRepository;
        this.userRepository = userRepository;
        this.postRepository = postRepository;
    }

    @Override
    @Transactional
    public void likePost(Long postId, String userEmail) {
        User user = userRepository.findByEmail(userEmail)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));
        Post post = postRepository.findById(postId)
                .orElseThrow(() -> new IllegalArgumentException("Post not found"));

        Optional<PostLike> existingLike = postLikeRepository.findByUserAndPost(user, post);

        if (existingLike.isPresent()) {
            // User has already liked the post, so unlike it.
            postLikeRepository.delete(existingLike.get());
            post.setLikeCount(post.getLikeCount() - 1);  //Decrement of Like
        } else {
            // User has not liked the post, so create a new like.
            PostLike newLike = new PostLike();
            newLike.setUser(user);
            newLike.setPost(post);
            newLike.setCreatedAt(LocalDateTime.now());
            postLikeRepository.save(newLike);
            post.setLikeCount(post.getLikeCount() + 1); //Increment


        }
        postRepository.save(post);
    }
}