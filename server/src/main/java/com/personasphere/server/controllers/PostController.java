package com.personasphere.server.controllers;

import com.personasphere.server.dto.comment.CreateCommentRequest;
import com.personasphere.server.dto.post.CreatePostRequest;
import com.personasphere.server.dto.post.PostResponse;
import com.personasphere.server.models.Comment;
import com.personasphere.server.models.Post;
import com.personasphere.server.models.User;
import com.personasphere.server.services.CommentService;
import com.personasphere.server.services.PostService;
import com.personasphere.server.services.PostServiceImpl;
import com.personasphere.server.services.PostLikeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;

import java.util.List;

@RestController
@RequestMapping("/api/posts")
public class PostController {

    private final PostService postService;
    private final PostLikeService postLikeService;
    private final CommentService commentService;

    @Autowired
    public PostController(PostService postService, PostLikeService postLikeService, CommentService commentService) {
        this.postService = postService;
        this.postLikeService = postLikeService;
        this.commentService = commentService;
    }

    @PostMapping("/create")
    public ResponseEntity<Post> createPost(@RequestBody CreatePostRequest request, @AuthenticationPrincipal User user) {
        // The 'user' parameter is automatically populated by Spring Security
        // with the details of the currently authenticated user.
        Post newPost = postService.createPost(request, user.getEmail());
        return ResponseEntity.ok(newPost);
    }

    @GetMapping
    public ResponseEntity<List<PostResponse>> getAllPosts() {
        List<PostResponse> posts = postService.getAllPosts();
        return ResponseEntity.ok(posts);
    }

    @PostMapping("/{postId}/like")
    public ResponseEntity<Void> toggleLikeOnPost(@PathVariable Long postId, @AuthenticationPrincipal User user) {
        postLikeService.likePost(postId, user.getEmail());
        return ResponseEntity.ok().build();
    }

    @PostMapping("/{postId}/comments")
    public ResponseEntity<Comment> createCommentOnPost(@PathVariable Long postId,
            @RequestBody CreateCommentRequest request, @AuthenticationPrincipal User user) {
        Comment newComment = commentService.createComment(postId, request, user.getEmail());
        return ResponseEntity.ok(newComment);
    }

    @PostMapping("/{postId}/like")
    public ResponseEntity<Void> likePost(@PathVariable Long postId) {
        PostServiceImpl.likePost(postId);
        return ResponseEntity.ok().build();
    }
}