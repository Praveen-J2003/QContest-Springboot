package com.qcontest.qcontestapp.service.impl;

import com.qcontest.qcontestapp.entity.*;
import com.qcontest.qcontestapp.dto.request.SubmissionRequest;
import com.qcontest.qcontestapp.dto.response.SubmissionResponse;
import com.qcontest.qcontestapp.enums.SubmissionStatus;
import com.qcontest.qcontestapp.exception.*;
import com.qcontest.qcontestapp.mapper.SubmissionMapper;
import com.qcontest.qcontestapp.repository.*;
import com.qcontest.qcontestapp.service.SubmissionService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class SubmissionServiceImpl implements SubmissionService {
    
    private final SubmissionRepository submissionRepository;
    private final ContestRepository contestRepository;
    private final QuestionRepository questionRepository;
    private final UserRepository userRepository;
    private final ContestHistoryRepository contestHistoryRepository;
    private final SubmissionMapper submissionMapper;
    
    @Override
    public SubmissionResponse createSubmission(SubmissionRequest request) {
        Contest contest = contestRepository.findById(request.getContestId())
                .orElseThrow(() -> new ContestNotFoundException("Contest not found with id: " + request.getContestId()));
        
        Question question = questionRepository.findById(request.getQuestionId())
                .orElseThrow(() -> new QuestionNotFoundException("Question not found with id: " + request.getQuestionId()));
        
        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new UserNotFoundException("User not found with id: " + request.getUserId()));
        
        // Check if user is participating in contest
        if (!contest.getParticipants().contains(user)) {
            throw new InvalidOperationException("User is not participating in this contest");
        }
        
        // Check if contest is in progress
        if (contest.getStatus() != com.qcontest.qcontestapp.enums.ContestStatus.IN_PROGRESS) {
            throw new InvalidOperationException("Cannot submit to contest that is not in progress");
        }
        
        // Check if question belongs to contest
        if (!contest.getQuestions().contains(question)) {
            throw new InvalidOperationException("Question does not belong to this contest");
        }
        
        Submission submission = submissionMapper.toEntity(request);
        submission.setContest(contest);
        submission.setQuestion(question);
        submission.setUser(user);
        
        Submission savedSubmission = submissionRepository.save(submission);
        return submissionMapper.toResponse(savedSubmission);
    }
    
    @Override
    public SubmissionResponse getSubmissionById(Long id) {
        Submission submission = submissionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Submission not found with id: " + id));
        return submissionMapper.toResponse(submission);
    }
    
    @Override
    public List<SubmissionResponse> getSubmissionsByUser(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new UserNotFoundException("User not found with id: " + userId));
        
        List<Submission> submissions = submissionRepository.findByUser(user);
        return submissionMapper.toResponseList(submissions);
    }
    
    @Override
    public List<SubmissionResponse> getSubmissionsByContest(Long contestId) {
        Contest contest = contestRepository.findById(contestId)
                .orElseThrow(() -> new ContestNotFoundException("Contest not found with id: " + contestId));
        
        List<Submission> submissions = submissionRepository.findByContest(contest);
        return submissionMapper.toResponseList(submissions);
    }
    
    @Override
    public List<SubmissionResponse> getSubmissionsByUserAndContest(Long userId, Long contestId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new UserNotFoundException("User not found with id: " + userId));
        
        Contest contest = contestRepository.findById(contestId)
                .orElseThrow(() -> new ContestNotFoundException("Contest not found with id: " + contestId));
        
        List<Submission> submissions = submissionRepository.findByContestAndUser(contest, user);
        return submissionMapper.toResponseList(submissions);
    }
    
    @Override
    public SubmissionResponse evaluateSubmission(Long submissionId, Integer score, SubmissionStatus status) {
        Submission submission = submissionRepository.findById(submissionId)
                .orElseThrow(() -> new RuntimeException("Submission not found with id: " + submissionId));
        
        submission.setScore(score);
        submission.setStatus(status);
        
        // Update user's total score if submission is accepted
        if (status == SubmissionStatus.ACCEPTED) {
            User user = submission.getUser();
            user.setTotalScore(user.getTotalScore() + score);
            userRepository.save(user);
            
            // Update contest history
            ContestHistory history = contestHistoryRepository
                    .findByUserAndContest(user, submission.getContest())
                    .orElse(new ContestHistory(user, submission.getContest(), 0, 0));
            
            history.setScore(history.getScore() + score);
            contestHistoryRepository.save(history);
        }
        
        Submission updatedSubmission = submissionRepository.save(submission);
        return submissionMapper.toResponse(updatedSubmission);
    }
}