package com.cravekart.foodordering.dto;

import com.cravekart.foodordering.enums.RestaurantStatus;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RestaurantResponse {

	private Long restaurantId;
    private Long ownerId;
    private String name;
    private String location;
    private RestaurantStatus status;
}
