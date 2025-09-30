package com.personasphere.server.dto.post;

import lombok.Data;

@Data
public class CreatePostRequest {
    private String title;
    private String content;
    private Long communityId;
    private String imageUrl; 
}