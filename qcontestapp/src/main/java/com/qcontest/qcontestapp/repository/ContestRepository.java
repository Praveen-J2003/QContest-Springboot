package com.qcontest.qcontestapp.repository;


import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.qcontest.qcontestapp.entity.Contest;
import com.qcontest.qcontestapp.entity.User;
import com.qcontest.qcontestapp.enums.ContestStatus;
import com.qcontest.qcontestapp.enums.DifficultyLevel;

@Repository
public interface ContestRepository extends JpaRepository<Contest, Long> {
    List<Contest> findByStatus(ContestStatus status);
    List<Contest> findByDifficultyLevel(DifficultyLevel difficultyLevel);
    List<Contest> findByCreator(User creator);
    
    @Query("SELECT c FROM Contest c WHERE :user MEMBER OF c.participants")
    List<Contest> findContestsByParticipant(@Param("user") User user);
    
    @Query("SELECT c FROM Contest c WHERE c.status = :status AND c.difficultyLevel = :difficultyLevel")
    List<Contest> findByStatusAndDifficultyLevel(@Param("status") ContestStatus status, 
                                                 @Param("difficultyLevel") DifficultyLevel difficultyLevel);
}