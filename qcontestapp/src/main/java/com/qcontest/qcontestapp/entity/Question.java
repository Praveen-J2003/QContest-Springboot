package com.qcontest.qcontestapp.entity;

import com.qcontest.qcontestapp.enums.DifficultyLevel;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "question")
@Data
@NoArgsConstructor
public class Question {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String title;
    private String description;
    private DifficultyLevel difficultyLevel;
    private Integer score;
    
    public Question(String title, String description, DifficultyLevel difficultyLevel, Integer score) {
        this.title = title;
        this.description = description;
        this.difficultyLevel = difficultyLevel;
        this.score = score;
    }
}
