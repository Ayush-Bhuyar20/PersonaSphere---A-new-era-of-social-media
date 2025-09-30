package com.personasphere.server.services;

import com.personasphere.server.dto.comment.CreateCommentRequest;
import com.personasphere.server.models.Comment;

public interface CommentService {
    Comment createComment(Long postId, CreateCommentRequest request, String authorEmail);
}