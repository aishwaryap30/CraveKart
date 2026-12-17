package com.cravekart.foodordering.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RestaurantRequest {

	 @NotNull(message = "Owner ID is required")
	    private Long ownerId;

	    @NotBlank(message = "Restaurant name is required")
	    @Size(max = 150, message = "Restaurant name cannot exceed 150 characters")
	    private String name;

	    @NotBlank(message = "Restaurant location is required")
	    @Size(max = 255, message = "Location cannot exceed 255 characters")
	    private String location;
}
