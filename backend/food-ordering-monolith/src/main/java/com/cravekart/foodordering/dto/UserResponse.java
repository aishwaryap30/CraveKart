package com.cravekart.foodordering.dto;

import java.time.LocalDateTime;

import com.cravekart.foodordering.enums.UserRole;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserResponse {

	 private Long userId;

	    private String fullName;

	    private String email;

	    private String phoneNumber;

	    private UserRole role;

	    private LocalDateTime createdAt;
}
