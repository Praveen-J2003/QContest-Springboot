package com.qcontest.qcontestapp.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.qcontest.qcontestapp.entity.Contest;
import com.qcontest.qcontestapp.entity.Question;
import com.qcontest.qcontestapp.entity.Submission;
import com.qcontest.qcontestapp.entity.User;
import com.qcontest.qcontestapp.enums.SubmissionStatus;

@Repository
public interface SubmissionRepository extends JpaRepository<Submission, Long> {
    List<Submission> findByContest(Contest contest);
    List<Submission> findByUser(User user);
    List<Submission> findByContestAndUser(Contest contest, User user);
    Optional<Submission> findByContestAndQuestionAndUser(Contest contest, Question question, User user);
    List<Submission> findByStatus(SubmissionStatus status);
    Long countByContestAndUserAndStatus(Contest contest, User user, SubmissionStatus status);
}
