package com.tarun.instagram_clone.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class PostRequest {

    @NotBlank(message = "Image URL is required")
    private String imageUrl;

    private String caption;
}

