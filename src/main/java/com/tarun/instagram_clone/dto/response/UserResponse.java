package com.tarun.instagram_clone.dto.response;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserResponse {
    private Long uid;
    private String uname;
    private String uemail;
    private int postCount;
    private int followerCount;
    private int followingCount;
}
