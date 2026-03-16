package com.qcontest.qcontestapp.dto.request;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class AttendContestRequest {
    
    @NotNull(message = "Contest ID is required")
    private Long contestId;
    
    @NotNull(message = "User ID is required")
    private Long userId;
}