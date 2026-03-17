package com.tarun.instagram_clone.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class CommentResponse {
    private Long commentid;
    private UserSummaryResponse user;
    private String content;
    private LocalDateTime createdAt;
}
