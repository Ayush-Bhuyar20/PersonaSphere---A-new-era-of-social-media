package com.personasphere.server.services;

import com.personasphere.server.dto.comment.CreateCommentRequest;
import com.personasphere.server.models.Comment;
import com.personasphere.server.models.Post;
import com.personasphere.server.models.User;
import com.personasphere.server.repositories.CommentRepository;
import com.personasphere.server.repositories.PostRepository;
import com.personasphere.server.repositories.UserRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class CommentServiceImpl implements CommentService {

    private final CommentRepository commentRepository;
    private final PostRepository postRepository;
    private final UserRepository userRepository;

    public CommentServiceImpl(CommentRepository commentRepository, PostRepository postRepository, UserRepository userRepository) {
        this.commentRepository = commentRepository;
        this.postRepository = postRepository;
        this.userRepository = userRepository;
    }

    @Override
    public Comment createComment(Long postId, CreateCommentRequest request, String authorEmail) {
        User author = userRepository.findByEmail(authorEmail)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));
        Post post = postRepository.findById(postId)
                .orElseThrow(() -> new IllegalArgumentException("Post not found"));

        Comment newComment = new Comment();
        newComment.setContent(request.getContent());
        newComment.setAuthor(author);
        newComment.setPost(post);
        newComment.setAnonymous(false); // Can be updated later
        newComment.setCreatedAt(LocalDateTime.now());
        post.setCommentCount(post.getCommentCount() + 1);
        postRepository.save(post);

        return commentRepository.save(newComment);
    }
}