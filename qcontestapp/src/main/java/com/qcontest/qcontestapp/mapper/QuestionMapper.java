package com.qcontest.qcontestapp.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

import com.qcontest.qcontestapp.dto.request.CreateQuestionRequest;
import com.qcontest.qcontestapp.dto.response.QuestionResponse;
import com.qcontest.qcontestapp.entity.Question;

@Mapper(componentModel = "spring")
public interface QuestionMapper {
    
    QuestionMapper INSTANCE = Mappers.getMapper(QuestionMapper.class);
    
    @Mapping(target = "id", ignore = true)
    Question toEntity(CreateQuestionRequest request);
    
    QuestionResponse toResponse(Question question);
    
    List<QuestionResponse> toResponseList(List<Question> questions);
}