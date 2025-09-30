package com.personasphere.server.services;

public interface PostLikeService {
    void likePost(Long postId, String userEmail);
}