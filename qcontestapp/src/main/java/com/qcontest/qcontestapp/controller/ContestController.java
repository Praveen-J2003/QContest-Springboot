package com.qcontest.qcontestapp.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.qcontest.qcontestapp.dto.request.AttendContestRequest;
import com.qcontest.qcontestapp.dto.request.CreateContestRequest;
import com.qcontest.qcontestapp.dto.response.ContestResponse;
import com.qcontest.qcontestapp.dto.response.LeaderboardResponse;
import com.qcontest.qcontestapp.enums.ContestStatus;
import com.qcontest.qcontestapp.enums.DifficultyLevel;
import com.qcontest.qcontestapp.service.ContestService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/contests")
@RequiredArgsConstructor
public class ContestController {

    private final ContestService contestService;

    @PostMapping
    public ResponseEntity<ContestResponse> createContest(@Valid @RequestBody CreateContestRequest request) {
        ContestResponse response = contestService.createContest(request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ContestResponse> getContestById(@PathVariable Long id) {
        ContestResponse response = contestService.getContestById(id);
        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<List<ContestResponse>> getAllContests() {
        List<ContestResponse> responses = contestService.getAllContests();
        return ResponseEntity.ok(responses);
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<List<ContestResponse>> getContestsByStatus(@PathVariable ContestStatus status) {
        List<ContestResponse> responses = contestService.getContestsByStatus(status);
        return ResponseEntity.ok(responses);
    }

    @GetMapping("/difficulty/{difficulty}")
    public ResponseEntity<List<ContestResponse>> getContestsByDifficulty(@PathVariable DifficultyLevel difficulty) {
        List<ContestResponse> responses = contestService.getContestsByDifficulty(difficulty);
        return ResponseEntity.ok(responses);
    }

    @PostMapping("/attend")
    public ResponseEntity<ContestResponse> attendContest(@Valid @RequestBody AttendContestRequest request) {
        ContestResponse response = contestService.attendContest(request);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/{id}/start")
    public ResponseEntity<ContestResponse> startContest(@PathVariable Long id) {
        ContestResponse response = contestService.startContest(id);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/{id}/end")
    public ResponseEntity<ContestResponse> endContest(@PathVariable Long id) {
        ContestResponse response = contestService.endContest(id);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}/leaderboard")
    public ResponseEntity<LeaderboardResponse> getLeaderboard(@PathVariable Long id) {
        LeaderboardResponse response = contestService.getLeaderboard(id);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<ContestResponse>> getUserContests(@PathVariable Long userId) {
        List<ContestResponse> responses = contestService.getUserContests(userId);
        return ResponseEntity.ok(responses);
    }
}