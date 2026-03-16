package com.qcontest.qcontestapp.service;

import java.util.List;

import com.qcontest.qcontestapp.dto.request.SubmissionRequest;
import com.qcontest.qcontestapp.dto.response.SubmissionResponse;
import com.qcontest.qcontestapp.enums.SubmissionStatus;

public interface SubmissionService {
    SubmissionResponse createSubmission(SubmissionRequest request);
    SubmissionResponse getSubmissionById(Long id);
    List<SubmissionResponse> getSubmissionsByUser(Long userId);
    List<SubmissionResponse> getSubmissionsByContest(Long contestId);
    List<SubmissionResponse> getSubmissionsByUserAndContest(Long userId, Long contestId);
    SubmissionResponse evaluateSubmission(Long submissionId, Integer score, SubmissionStatus status);
}