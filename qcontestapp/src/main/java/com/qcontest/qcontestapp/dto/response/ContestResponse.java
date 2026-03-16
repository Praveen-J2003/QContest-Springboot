package com.qcontest.qcontestapp.dto.response;

import java.time.LocalDateTime;
import java.util.List;

import com.qcontest.qcontestapp.enums.ContestStatus;
import com.qcontest.qcontestapp.enums.DifficultyLevel;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ContestResponse {
    private Long id;
    private String name;
    private DifficultyLevel difficultyLevel;
    private ContestStatus status;
    private UserResponse creator;
    private List<QuestionResponse> questions;
    private List<UserResponse> participants;
    private Integer participantCount;
    private Integer questionCount;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
}