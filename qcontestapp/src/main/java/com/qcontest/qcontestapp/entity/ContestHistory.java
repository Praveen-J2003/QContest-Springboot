package com.qcontest.qcontestapp.entity;


import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "contest_history")
@Data
@NoArgsConstructor
public class ContestHistory {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;
    
    @ManyToOne
    @JoinColumn(name = "contest_id")
    private Contest contest;
    
    private Integer score;

    @Column(name = "contest_rank")
    private Integer rank;
    
    private LocalDateTime attendedAt = LocalDateTime.now();
    
    public ContestHistory(User user, Contest contest, Integer score, Integer rank) {
        this.user = user;
        this.contest = contest;
        this.score = score;
        this.rank = rank;
    }
}