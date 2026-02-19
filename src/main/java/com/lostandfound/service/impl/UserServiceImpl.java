package com.lostandfound.service.impl;

import com.lostandfound.dto.request.UpdateUserRequest;
import com.lostandfound.dto.response.UserResponse;
import com.lostandfound.entity.User;
import com.lostandfound.exception.ResourceNotFoundException;
import com.lostandfound.repository.UserRepository;
import com.lostandfound.service.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    @Override
    @Transactional(readOnly = true)
    public List<UserResponse> getAllUsers() {
        log.info("Fetching all users");
        return userRepository.findAll().stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public UserResponse getUserById(Long id) {
        log.info("Fetching user with id: {}", id);
        User user = findUserById(id);
        return toResponse(user);
    }

    @Override
    @Transactional
    public UserResponse updateUser(Long id, UpdateUserRequest request) {
        log.info("Updating user with id: {}", id);
        User user = findUserById(id);

        if (request.getFullName() != null) user.setFullName(request.getFullName());
        if (request.getContactNumber() != null) user.setContactNumber(request.getContactNumber());
        if (request.getRole() != null) user.setRole(request.getRole());

        userRepository.save(user);
        log.info("User updated: {}", user.getEmail());
        return toResponse(user);
    }

    @Override
    @Transactional
    public void deleteUser(Long id) {
        log.info("Deleting user with id: {}", id);
        User user = findUserById(id);
        userRepository.delete(user);
        log.info("User deleted: {}", user.getEmail());
    }

    @Override
    @Transactional(readOnly = true)
    public UserResponse getCurrentUser(String email) {
        log.debug("Fetching current user: {}", email);
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found: " + email));
        return toResponse(user);
    }

    private User findUserById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + id));
    }

    private UserResponse toResponse(User user) {
        return UserResponse.builder()
                .id(user.getId())
                .email(user.getEmail())
                .fullName(user.getFullName())
                .contactNumber(user.getContactNumber())
                .role(user.getRole())
                .createdAt(user.getCreatedAt())
                .build();
    }
}
