package com.qcontest.qcontestapp.dto.response;

import java.time.LocalDateTime;

import com.qcontest.qcontestapp.enums.SubmissionStatus;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SubmissionResponse {
    private Long id;
    private Long contestId;
    private String contestName;
    private Long questionId;
    private String questionTitle;
    private Long userId;
    private String username;
    private SubmissionStatus status;
    private Integer score;
    private LocalDateTime submittedAt;
}