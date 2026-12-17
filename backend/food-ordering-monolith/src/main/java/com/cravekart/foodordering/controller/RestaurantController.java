package com.cravekart.foodordering.controller;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.cravekart.foodordering.dto.RestaurantRequest;
import com.cravekart.foodordering.dto.RestaurantResponse;
import com.cravekart.foodordering.dto.RestaurantUpdateRequest;
import com.cravekart.foodordering.service.RestaurantService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/restaurants")
@RequiredArgsConstructor
public class RestaurantController {

	 private final RestaurantService restaurantService;
	 
	 @PostMapping
	 public ResponseEntity<RestaurantResponse> registerRestaurant(
	         @Valid @RequestBody RestaurantRequest request) {

	     RestaurantResponse response =
	             restaurantService.registerRestaurant(request);

	     return new ResponseEntity<>(response, HttpStatus.CREATED);
	 }
	 
	 @GetMapping("/{restaurantId}")
	 public ResponseEntity<RestaurantResponse> getRestaurantById(
	         @PathVariable Long restaurantId) {

	     return ResponseEntity.ok(
	             restaurantService.getRestaurantById(restaurantId));
	 }
	 
	 @GetMapping
	 public ResponseEntity<Page<RestaurantResponse>> getRestaurants(

	         @RequestParam(defaultValue = "0") int page,

	         @RequestParam(defaultValue = "5") int size,

	         @RequestParam(defaultValue = "restaurantId") String sortBy,

	         @RequestParam(defaultValue = "asc") String direction) {

	     Sort sort = direction.equalsIgnoreCase("desc")
	             ? Sort.by(sortBy).descending()
	             : Sort.by(sortBy).ascending();

	     Pageable pageable = PageRequest.of(page, size, sort);

	     return ResponseEntity.ok(
	             restaurantService.getAllActiveRestaurants(pageable));
	 }
	 
	 
	 @GetMapping("/search")
	 public ResponseEntity<Page<RestaurantResponse>> searchRestaurants(
	         @RequestParam String location,

	         @RequestParam(defaultValue = "0") int page,

	         @RequestParam(defaultValue = "5") int size) {

	     Pageable pageable = PageRequest.of(page, size);

	     return ResponseEntity.ok(
	             restaurantService.searchRestaurantsByLocation(
	                     location, pageable));
	 }
	 
	 @PutMapping("/{restaurantId}")
	 public ResponseEntity<RestaurantResponse> updateRestaurant(
	         @PathVariable Long restaurantId,
	         @Valid @RequestBody RestaurantUpdateRequest request) {

	     return ResponseEntity.ok(
	             restaurantService.updateRestaurant(restaurantId, request));
	 }
	
	 @PatchMapping("/{restaurantId}/status")
	 public ResponseEntity<RestaurantResponse> updateRestaurantStatus(
	         @PathVariable Long restaurantId,
	         @RequestParam String status) {

	     return ResponseEntity.ok(
	             restaurantService.updateRestaurantStatus(
	                     restaurantId, status));
	 }
	 
}
