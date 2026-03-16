package com.qcontest.qcontestapp.service;

import java.util.List;

import com.qcontest.qcontestapp.dto.request.CreateUserRequest;
import com.qcontest.qcontestapp.dto.response.UserResponse;

public interface UserService {
    UserResponse createUser(CreateUserRequest request);
    UserResponse getUserById(Long id);
    UserResponse getUserByUsername(String username);
    List<UserResponse> getAllUsers();
    UserResponse updateUserScore(Long id, Integer score);
    void deleteUser(Long id);
}