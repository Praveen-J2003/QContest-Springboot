package com.qcontest.qcontestapp.service;

import java.util.List;

import com.qcontest.qcontestapp.dto.request.CreateQuestionRequest;
import com.qcontest.qcontestapp.dto.response.QuestionResponse;
import com.qcontest.qcontestapp.enums.DifficultyLevel;

public interface QuestionService {
    QuestionResponse createQuestion(CreateQuestionRequest request);
    QuestionResponse getQuestionById(Long id);
    List<QuestionResponse> getAllQuestions();
    List<QuestionResponse> getQuestionsByDifficulty(DifficultyLevel difficultyLevel);
    QuestionResponse updateQuestion(Long id, CreateQuestionRequest request);
    void deleteQuestion(Long id);
}