package com.qcontest.qcontestapp.service.impl;

import com.qcontest.qcontestapp.entity.Question;
import com.qcontest.qcontestapp.dto.request.CreateQuestionRequest;
import com.qcontest.qcontestapp.dto.response.QuestionResponse;
import com.qcontest.qcontestapp.enums.DifficultyLevel;
import com.qcontest.qcontestapp.exception.QuestionNotFoundException;
import com.qcontest.qcontestapp.mapper.QuestionMapper;
import com.qcontest.qcontestapp.repository.QuestionRepository;
import com.qcontest.qcontestapp.service.QuestionService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class QuestionServiceImpl implements QuestionService {
    
    private final QuestionRepository questionRepository;
    private final QuestionMapper questionMapper;
    
    @Override
    public QuestionResponse createQuestion(CreateQuestionRequest request) {
        Question question = questionMapper.toEntity(request);
        Question savedQuestion = questionRepository.save(question);
        return questionMapper.toResponse(savedQuestion);
    }
    
    @Override
    public QuestionResponse getQuestionById(Long id) {
        Question question = questionRepository.findById(id)
                .orElseThrow(() -> new QuestionNotFoundException("Question not found with id: " + id));
        return questionMapper.toResponse(question);
    }
    
    @Override
    public List<QuestionResponse> getAllQuestions() {
        List<Question> questions = questionRepository.findAll();
        return questionMapper.toResponseList(questions);
    }
    
    @Override
    public List<QuestionResponse> getQuestionsByDifficulty(DifficultyLevel difficultyLevel) {
        List<Question> questions = questionRepository.findByDifficultyLevel(difficultyLevel);
        return questionMapper.toResponseList(questions);
    }
    
    @Override
    public QuestionResponse updateQuestion(Long id, CreateQuestionRequest request) {
        Question question = questionRepository.findById(id)
                .orElseThrow(() -> new QuestionNotFoundException("Question not found with id: " + id));
        
        question.setTitle(request.getTitle());
        question.setDescription(request.getDescription());
        question.setDifficultyLevel(request.getDifficultyLevel());
        question.setScore(request.getScore());
        
        Question updatedQuestion = questionRepository.save(question);
        return questionMapper.toResponse(updatedQuestion);
    }
    
    @Override
    public void deleteQuestion(Long id) {
        if (!questionRepository.existsById(id)) {
            throw new QuestionNotFoundException("Question not found with id: " + id);
        }
        questionRepository.deleteById(id);
    }
}