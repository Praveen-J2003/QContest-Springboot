package com.qcontest.qcontestapp.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.springframework.beans.factory.annotation.Autowired;

import com.qcontest.qcontestapp.dto.request.SubmissionRequest;
import com.qcontest.qcontestapp.dto.response.SubmissionResponse;
import com.qcontest.qcontestapp.entity.Submission;

@Mapper(componentModel = "spring", uses = {UserMapper.class, QuestionMapper.class, ContestMapper.class})
public abstract class SubmissionMapper {
    
    @Autowired
    protected UserMapper userMapper;
    
    @Autowired
    protected QuestionMapper questionMapper;
    
    @Autowired
    protected ContestMapper contestMapper;
    
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "contest", ignore = true)
    @Mapping(target = "question", ignore = true)
    @Mapping(target = "user", ignore = true)
    @Mapping(target = "status", constant = "PENDING")
    @Mapping(target = "score", ignore = true)
    @Mapping(target = "submittedAt", expression = "java(java.time.LocalDateTime.now())")
    public abstract Submission toEntity(SubmissionRequest request);
    
    @Mapping(target = "contestId", expression = "java(submission.getContest() != null ? submission.getContest().getId() : null)")
    @Mapping(target = "contestName", expression = "java(submission.getContest() != null ? submission.getContest().getName() : null)")
    @Mapping(target = "questionId", expression = "java(submission.getQuestion() != null ? submission.getQuestion().getId() : null)")
    @Mapping(target = "questionTitle", expression = "java(submission.getQuestion() != null ? submission.getQuestion().getTitle() : null)")
    @Mapping(target = "userId", expression = "java(submission.getUser() != null ? submission.getUser().getId() : null)")
    @Mapping(target = "username", expression = "java(submission.getUser() != null ? submission.getUser().getUsername() : null)")
    public abstract SubmissionResponse toResponse(Submission submission);
    
    public abstract List<SubmissionResponse> toResponseList(List<Submission> submissions);
}