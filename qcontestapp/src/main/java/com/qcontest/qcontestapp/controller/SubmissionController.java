package com.qcontest.qcontestapp.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.qcontest.qcontestapp.dto.request.SubmissionRequest;
import com.qcontest.qcontestapp.dto.response.SubmissionResponse;
import com.qcontest.qcontestapp.enums.SubmissionStatus;
import com.qcontest.qcontestapp.service.SubmissionService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/submissions")
@RequiredArgsConstructor
public class SubmissionController {

    private final SubmissionService submissionService;

    @PostMapping
    public ResponseEntity<SubmissionResponse> createSubmission(@Valid @RequestBody SubmissionRequest request) {
        SubmissionResponse response = submissionService.createSubmission(request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<SubmissionResponse> getSubmissionById(@PathVariable Long id) {
        SubmissionResponse response = submissionService.getSubmissionById(id);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<SubmissionResponse>> getSubmissionsByUser(@PathVariable Long userId) {
        List<SubmissionResponse> responses = submissionService.getSubmissionsByUser(userId);
        return ResponseEntity.ok(responses);
    }

    @GetMapping("/contest/{contestId}")
    public ResponseEntity<List<SubmissionResponse>> getSubmissionsByContest(@PathVariable Long contestId) {
        List<SubmissionResponse> responses = submissionService.getSubmissionsByContest(contestId);
        return ResponseEntity.ok(responses);
    }

    @GetMapping("/user/{userId}/contest/{contestId}")
    public ResponseEntity<List<SubmissionResponse>> getSubmissionsByUserAndContest(
            @PathVariable Long userId, @PathVariable Long contestId) {
        List<SubmissionResponse> responses = submissionService.getSubmissionsByUserAndContest(userId, contestId);
        return ResponseEntity.ok(responses);
    }

    @PutMapping("/{id}/evaluate")
    public ResponseEntity<SubmissionResponse> evaluateSubmission(
            @PathVariable Long id,
            @RequestParam Integer score,
            @RequestParam SubmissionStatus status) {
        SubmissionResponse response = submissionService.evaluateSubmission(id, score, status);
        return ResponseEntity.ok(response);
    }
}