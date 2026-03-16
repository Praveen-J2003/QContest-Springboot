package com.qcontest.qcontestapp.mapper;

import java.util.List;
import java.util.stream.Collectors;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.springframework.beans.factory.annotation.Autowired;

import com.qcontest.qcontestapp.dto.request.CreateContestRequest;
import com.qcontest.qcontestapp.dto.response.ContestResponse;
import com.qcontest.qcontestapp.dto.response.QuestionResponse;
import com.qcontest.qcontestapp.dto.response.UserResponse;
import com.qcontest.qcontestapp.entity.Contest;

@Mapper(componentModel = "spring", uses = {UserMapper.class, QuestionMapper.class})
public abstract class ContestMapper {
    
    @Autowired
    protected UserMapper userMapper;
    
    @Autowired
    protected QuestionMapper questionMapper;
    
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "status", constant = "CREATED")
    @Mapping(target = "creator", ignore = true)
    @Mapping(target = "questions", ignore = true)
    @Mapping(target = "participants", ignore = true)
    @Mapping(target = "submissions", ignore = true)
    @Mapping(target = "startTime", ignore = true)
    @Mapping(target = "endTime", ignore = true)
    public abstract Contest toEntity(CreateContestRequest request);
    
    @Mapping(target = "creator", expression = "java(mapCreator(contest))")
    @Mapping(target = "questions", expression = "java(mapQuestions(contest))")
    @Mapping(target = "participants", expression = "java(mapParticipants(contest))")
    @Mapping(target = "participantCount", expression = "java(contest.getParticipants() != null ? contest.getParticipants().size() : 0)")
    @Mapping(target = "questionCount", expression = "java(contest.getQuestions() != null ? contest.getQuestions().size() : 0)")
    public abstract ContestResponse toResponse(Contest contest);
    
    protected UserResponse mapCreator(Contest contest) {
        if (contest.getCreator() == null) return null;
        return userMapper.toResponse(contest.getCreator());
    }
    
    protected List<QuestionResponse> mapQuestions(Contest contest) {
        if (contest.getQuestions() == null) return null;
        return contest.getQuestions().stream()
                .map(questionMapper::toResponse)
                .collect(Collectors.toList());
    }
    
    protected List<UserResponse> mapParticipants(Contest contest) {
        if (contest.getParticipants() == null) return null;
        return contest.getParticipants().stream()
                .map(userMapper::toResponse)
                .collect(Collectors.toList());
    }
    
    public abstract List<ContestResponse> toResponseList(List<Contest> contests);
}