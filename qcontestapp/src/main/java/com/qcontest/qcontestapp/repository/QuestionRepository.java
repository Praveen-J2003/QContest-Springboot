package com.qcontest.qcontestapp.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.qcontest.qcontestapp.entity.Question;
import com.qcontest.qcontestapp.enums.DifficultyLevel;

@Repository
public interface QuestionRepository extends JpaRepository<Question, Long> {
    List<Question> findByDifficultyLevel(DifficultyLevel difficultyLevel);
    List<Question> findByScoreGreaterThanEqual(Integer score);
    List<Question> findByDifficultyLevelAndScoreGreaterThanEqual(DifficultyLevel difficultyLevel, Integer score);
}