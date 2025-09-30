package com.personasphere.server.dto.post;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class PostResponse {
    private Long id;
    private String title;
    private String content;
    private String imageUrl;
    private AuthorDto author;
    private CommunityDto community;
    private LocalDateTime createdAt;

    private int likeCount;
    private int commentCount;

    @Data
    public static class AuthorDto {
        private Long id;
        private String username;
    }

    @Data
    public static class CommunityDto {
        private Long id;
        private String name;
    }
    
}