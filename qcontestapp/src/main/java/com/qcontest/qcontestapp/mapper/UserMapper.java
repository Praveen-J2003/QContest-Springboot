package com.qcontest.qcontestapp.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

import com.qcontest.qcontestapp.dto.request.CreateUserRequest;
import com.qcontest.qcontestapp.dto.response.UserResponse;
import com.qcontest.qcontestapp.entity.User;

@Mapper(componentModel = "spring")
public interface UserMapper {
    
    UserMapper INSTANCE = Mappers.getMapper(UserMapper.class);
    
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "totalScore", constant = "0")
    @Mapping(target = "createdContests", ignore = true)
    @Mapping(target = "contestHistories", ignore = true)
    User toEntity(CreateUserRequest request);
    

    UserResponse toResponse(User user);
    
    List<UserResponse> toResponseList(List<User> users);
}