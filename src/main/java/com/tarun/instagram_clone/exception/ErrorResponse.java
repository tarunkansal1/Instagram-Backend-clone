package com.tarun.instagram_clone.exception;

import lombok.*;

import java.time.LocalDateTime;
import java.util.Map;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ErrorResponse {
    private int status;
    private String message;
    private String error;
    private Map<String, String> fieldErrors;
    private LocalDateTime timestamp;

}
