package com.lostandfound.service;

import com.lostandfound.dto.request.UpdateUserRequest;
import com.lostandfound.dto.response.UserResponse;

import java.util.List;

public interface UserService {
    List<UserResponse> getAllUsers();
    UserResponse getUserById(Long id);
    UserResponse updateUser(Long id, UpdateUserRequest request);
    void deleteUser(Long id);
    UserResponse getCurrentUser(String email);
}
