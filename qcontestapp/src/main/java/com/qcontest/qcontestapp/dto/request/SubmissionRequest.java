package com.qcontest.qcontestapp.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class SubmissionRequest {
    
    @NotNull(message = "Contest ID is required")
    private Long contestId;
    
    @NotNull(message = "Question ID is required")
    private Long questionId;
    
    @NotNull(message = "User ID is required")
    private Long userId;
    
    @NotBlank(message = "Code is required")
    private String code;
}