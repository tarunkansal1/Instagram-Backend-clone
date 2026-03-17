package com.tarun.instagram_clone.dto.response;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class PostResponse {
    private Long postid;
    private UserSummaryResponse user;
    private String imageUrl;
    private String caption;
    private LocalDateTime createdAt;
    private long likeCount;
    private int commentCount;
}
