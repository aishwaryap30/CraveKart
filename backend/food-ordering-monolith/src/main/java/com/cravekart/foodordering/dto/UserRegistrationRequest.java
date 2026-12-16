package com.cravekart.foodordering.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserRegistrationRequest {

	   @NotBlank(message = "Full name is required")
	    @Size(min = 2, max = 100, message = "Full name must be between 2 and 100 characters")
	    private String fullName;

	    @NotBlank(message = "Email is required")
	    @Email(message = "Please provide a valid email address")
	    private String email;

	    @NotBlank(message = "Password is required")
	    @Size(min = 8, message = "Password must contain at least 8 characters")
	    private String password;

	    @Pattern(
	        regexp = "^[0-9]{10,15}$",
	        message = "Phone number must contain 10 to 15 digits"
	    )
	    private String phoneNumber;
	
}
