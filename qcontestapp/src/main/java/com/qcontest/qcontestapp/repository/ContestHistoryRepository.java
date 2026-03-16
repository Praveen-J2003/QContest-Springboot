package com.qcontest.qcontestapp.repository;


import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.qcontest.qcontestapp.entity.Contest;
import com.qcontest.qcontestapp.entity.ContestHistory;
import com.qcontest.qcontestapp.entity.User;

@Repository
public interface ContestHistoryRepository extends JpaRepository<ContestHistory, Long> {
    List<ContestHistory> findByUser(User user);
    List<ContestHistory> findByContest(Contest contest);
    Optional<ContestHistory> findByUserAndContest(User user, Contest contest);
    
    @Query("SELECT ch FROM ContestHistory ch WHERE ch.contest = :contest ORDER BY ch.score DESC")
    List<ContestHistory> findLeaderboardByContest(@Param("contest") Contest contest);
    
    @Query("SELECT ch FROM ContestHistory ch WHERE ch.user = :user ORDER BY ch.attendedAt DESC")
    List<ContestHistory> findUserContestHistory(@Param("user") User user);
}
