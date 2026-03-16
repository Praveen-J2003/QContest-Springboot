package com.qcontest.qcontestapp.service.impl;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.qcontest.qcontestapp.dto.request.AttendContestRequest;
import com.qcontest.qcontestapp.dto.request.CreateContestRequest;
import com.qcontest.qcontestapp.dto.response.ContestResponse;
import com.qcontest.qcontestapp.dto.response.LeaderboardResponse;
import com.qcontest.qcontestapp.entity.Contest;
import com.qcontest.qcontestapp.entity.ContestHistory;
import com.qcontest.qcontestapp.entity.Question;
import com.qcontest.qcontestapp.entity.User;
import com.qcontest.qcontestapp.enums.ContestStatus;
import com.qcontest.qcontestapp.enums.DifficultyLevel;
import com.qcontest.qcontestapp.exception.ContestNotFoundException;
import com.qcontest.qcontestapp.exception.InvalidOperationException;
import com.qcontest.qcontestapp.exception.UserNotFoundException;
import com.qcontest.qcontestapp.mapper.ContestHistoryMapper;
import com.qcontest.qcontestapp.mapper.ContestMapper;
import com.qcontest.qcontestapp.repository.ContestHistoryRepository;
import com.qcontest.qcontestapp.repository.ContestRepository;
import com.qcontest.qcontestapp.repository.QuestionRepository;
import com.qcontest.qcontestapp.repository.UserRepository;
import com.qcontest.qcontestapp.service.ContestService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class ContestServiceImpl implements ContestService {
    
    private final ContestRepository contestRepository;
    private final UserRepository userRepository;
    private final QuestionRepository questionRepository;
    private final ContestHistoryRepository contestHistoryRepository;
    private final ContestMapper contestMapper;
    private final ContestHistoryMapper contestHistoryMapper;
    
    @Override
    public ContestResponse createContest(CreateContestRequest request) {
        User creator = userRepository.findById(request.getCreatorId())
                .orElseThrow(() -> new UserNotFoundException("Creator not found with id: " + request.getCreatorId()));
        
        Contest contest = contestMapper.toEntity(request);
        contest.setCreator(creator);
        
        if (request.getQuestionIds() != null && !request.getQuestionIds().isEmpty()) {
            List<Question> questions = questionRepository.findAllById(request.getQuestionIds());
            contest.setQuestions(questions);
        }
        
        Contest savedContest = contestRepository.save(contest);
        return contestMapper.toResponse(savedContest);
    }
    
    @Override
    public ContestResponse getContestById(Long id) {
        Contest contest = contestRepository.findById(id)
                .orElseThrow(() -> new ContestNotFoundException("Contest not found with id: " + id));
        return contestMapper.toResponse(contest);
    }
    
    @Override
    public List<ContestResponse> getAllContests() {
        List<Contest> contests = contestRepository.findAll();
        return contestMapper.toResponseList(contests);
    }
    
    @Override
    public List<ContestResponse> getContestsByStatus(ContestStatus status) {
        List<Contest> contests = contestRepository.findByStatus(status);
        return contestMapper.toResponseList(contests);
    }
    
    @Override
    public List<ContestResponse> getContestsByDifficulty(DifficultyLevel difficultyLevel) {
        List<Contest> contests = contestRepository.findByDifficultyLevel(difficultyLevel);
        return contestMapper.toResponseList(contests);
    }
    
    @Override
    public ContestResponse attendContest(AttendContestRequest request) {
        Contest contest = contestRepository.findById(request.getContestId())
                .orElseThrow(() -> new ContestNotFoundException("Contest not found with id: " + request.getContestId()));
        
        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new UserNotFoundException("User not found with id: " + request.getUserId()));
        
        if (contest.getStatus() != ContestStatus.CREATED) {
            throw new InvalidOperationException("Cannot attend contest that has already started or completed");
        }
        
        if (contest.getParticipants().contains(user)) {
            throw new InvalidOperationException("User already attending this contest");
        }
        
        contest.getParticipants().add(user);
        Contest updatedContest = contestRepository.save(contest);
        return contestMapper.toResponse(updatedContest);
    }
    
    @Override
    public ContestResponse startContest(Long contestId) {
        Contest contest = contestRepository.findById(contestId)
                .orElseThrow(() -> new ContestNotFoundException("Contest not found with id: " + contestId));
        
        if (contest.getStatus() != ContestStatus.CREATED) {
            throw new InvalidOperationException("Contest cannot be started from current state: " + contest.getStatus());
        }
        
        if (contest.getQuestions().isEmpty()) {
            throw new InvalidOperationException("Cannot start contest with no questions");
        }
        
        contest.setStatus(ContestStatus.IN_PROGRESS);
        contest.setStartTime(LocalDateTime.now());
        
        Contest updatedContest = contestRepository.save(contest);
        return contestMapper.toResponse(updatedContest);
    }
    
    @Override
    public ContestResponse endContest(Long contestId) {
        Contest contest = contestRepository.findById(contestId)
                .orElseThrow(() -> new ContestNotFoundException("Contest not found with id: " + contestId));
        
        if (contest.getStatus() != ContestStatus.IN_PROGRESS) {
            throw new InvalidOperationException("Only in-progress contests can be ended");
        }
        
        contest.setStatus(ContestStatus.COMPLETED);
        contest.setEndTime(LocalDateTime.now());
        
        // Generate contest history and calculate rankings
        generateContestHistory(contest);
        
        Contest updatedContest = contestRepository.save(contest);
        return contestMapper.toResponse(updatedContest);
    }
    
    @Override
    public LeaderboardResponse getLeaderboard(Long contestId) {
        Contest contest = contestRepository.findById(contestId)
                .orElseThrow(() -> new ContestNotFoundException("Contest not found with id: " + contestId));
        
        List<ContestHistory> histories = contestHistoryRepository.findLeaderboardByContest(contest);
        
        // Assign ranks
        for (int i = 0; i < histories.size(); i++) {
            histories.get(i).setRank(i + 1);
        }
        
        return contestHistoryMapper.toLeaderboardResponse(contestId, contest.getName(), histories);
    }
    
    @Override
    public List<ContestResponse> getUserContests(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new UserNotFoundException("User not found with id: " + userId));
        
        List<Contest> contests = contestRepository.findByCreator(user);
        contests.addAll(contestRepository.findContestsByParticipant(user));
        
        return contestMapper.toResponseList(contests.stream().distinct().collect(Collectors.toList()));
    }
    
    private void generateContestHistory(Contest contest) {
        // This will be implemented with submission logic
        // For now, create basic history for participants
        for (User participant : contest.getParticipants()) {
            ContestHistory history = new ContestHistory();
            history.setUser(participant);
            history.setContest(contest);
            history.setScore(0); // Will be calculated from submissions
            contestHistoryRepository.save(history);
        }
    }
}