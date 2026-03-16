package com.qcontest.qcontestapp.dto.request;

import java.util.List;

import com.qcontest.qcontestapp.enums.DifficultyLevel;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class CreateContestRequest {
    
    @NotBlank(message = "Contest name is required")
    @Size(min = 3, max = 100, message = "Contest name must be between 3 and 100 characters")
    private String name;
    
    @NotNull(message = "Difficulty level is required")
    private DifficultyLevel difficultyLevel;
    
    @NotNull(message = "Creator ID is required")
    private Long creatorId;
    
    private List<Long> questionIds;
}