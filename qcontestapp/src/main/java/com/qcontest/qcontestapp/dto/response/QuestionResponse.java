package com.qcontest.qcontestapp.dto.response;

import com.qcontest.qcontestapp.enums.DifficultyLevel;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class QuestionResponse {
    private Long id;
    private String title;
    private String description;
    private DifficultyLevel difficultyLevel;
    private Integer score;
}