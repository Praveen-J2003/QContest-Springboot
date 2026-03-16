package com.qcontest.qcontestapp.service;

import java.util.List;

import com.qcontest.qcontestapp.dto.request.AttendContestRequest;
import com.qcontest.qcontestapp.dto.request.CreateContestRequest;
import com.qcontest.qcontestapp.dto.response.ContestResponse;
import com.qcontest.qcontestapp.dto.response.LeaderboardResponse;
import com.qcontest.qcontestapp.enums.ContestStatus;
import com.qcontest.qcontestapp.enums.DifficultyLevel;

public interface ContestService {
    ContestResponse createContest(CreateContestRequest request);
    ContestResponse getContestById(Long id);
    List<ContestResponse> getAllContests();
    List<ContestResponse> getContestsByStatus(ContestStatus status);
    List<ContestResponse> getContestsByDifficulty(DifficultyLevel difficultyLevel);
    ContestResponse attendContest(AttendContestRequest request);
    ContestResponse startContest(Long contestId);
    ContestResponse endContest(Long contestId);
    LeaderboardResponse getLeaderboard(Long contestId);
    List<ContestResponse> getUserContests(Long userId);
}