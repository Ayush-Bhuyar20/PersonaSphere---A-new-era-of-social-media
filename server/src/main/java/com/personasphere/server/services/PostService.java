package com.personasphere.server.services;

import com.personasphere.server.dto.post.CreatePostRequest;
import com.personasphere.server.dto.post.PostResponse;
import com.personasphere.server.models.Post;



import java.util.List;

public interface PostService {
    Post createPost(CreatePostRequest request, String authorEmail);
    List<PostResponse> getAllPosts();
}
