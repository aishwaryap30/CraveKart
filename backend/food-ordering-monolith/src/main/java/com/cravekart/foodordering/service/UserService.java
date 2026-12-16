package com.cravekart.foodordering.service;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.cravekart.foodordering.dto.UpdateUserRequest;
import com.cravekart.foodordering.dto.UserRegistrationRequest;
import com.cravekart.foodordering.dto.UserResponse;
import com.cravekart.foodordering.entity.User;
import com.cravekart.foodordering.enums.UserRole;
import com.cravekart.foodordering.exception.DuplicateResourceException;
import com.cravekart.foodordering.exception.ResourceNotFoundException;
import com.cravekart.foodordering.repository.UserRepository;

@Service
public class UserService {
	
	private final UserRepository userRepository;

	private final PasswordEncoder passwordEncoder;
	
	private static final Logger log =
	        LoggerFactory.getLogger(UserService.class);

    public UserService(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder) {

        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    private UserResponse convertToResponse(User user) {

        UserResponse response = new UserResponse();

        response.setUserId(user.getUserId());
        response.setFullName(user.getFullName());
        response.setEmail(user.getEmail());
        response.setPhoneNumber(user.getPhoneNumber());
        response.setRole(user.getRole());
        response.setCreatedAt(user.getCreatedAt());

        return response;
    }
    
    public UserResponse registerUser(UserRegistrationRequest request) {

        log.info("User registration process started");

        if (userRepository.existsByEmail(request.getEmail())) {

            log.warn("Registration failed: email already exists");

            throw new DuplicateResourceException(
                    "Email already registered: " + request.getEmail()
            );
        }

        User user = new User();

        user.setFullName(request.getFullName());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setPhoneNumber(request.getPhoneNumber());
        user.setRole(UserRole.CUSTOMER);

        User savedUser = userRepository.save(user);

        log.info("User registered successfully with ID: {}",
                savedUser.getUserId());

        return convertToResponse(savedUser);
    }
    
    
    public UserResponse getUserById(Long userId) {

        log.info("Fetching user with ID: {}", userId);

        User user = userRepository.findById(userId)
                .orElseThrow(() -> {
                    log.warn("User not found with ID: {}", userId);

                    return new ResourceNotFoundException(
                            "User not found with ID: " + userId
                    );
                });

        return convertToResponse(user);
    }
    
    
    public UserResponse updateUser(Long userId, UpdateUserRequest request) {

        // 1. Find existing user
        User user = userRepository.findById(userId)
                .orElseThrow(() ->
                        new RuntimeException("User not found with ID: " + userId));

        // 2. Update allowed fields
        user.setFullName(request.getFullName());
        user.setPhoneNumber(request.getPhoneNumber());

        // 3. Save updated user
        User updatedUser = userRepository.save(user);

        // 4. Convert Entity to DTO
        UserResponse response = new UserResponse();

        response.setUserId(updatedUser.getUserId());
        response.setFullName(updatedUser.getFullName());
        response.setEmail(updatedUser.getEmail());
        response.setPhoneNumber(updatedUser.getPhoneNumber());
        response.setRole(updatedUser.getRole());
        response.setCreatedAt(updatedUser.getCreatedAt());

        return response;
    }
    
    public Page<UserResponse> getAllUsers(Pageable pageable) {

        // Fetch users from database with pagination
        Page<User> userPage = userRepository.findAll(pageable);

        // Convert User entities into UserResponse DTOs
        return userPage.map(user -> {

            UserResponse response = new UserResponse();

            response.setUserId(user.getUserId());
            response.setFullName(user.getFullName());
            response.setEmail(user.getEmail());
            response.setPhoneNumber(user.getPhoneNumber());
            response.setRole(user.getRole());
            response.setCreatedAt(user.getCreatedAt());

            return response;
        });
    }

}
