package com.cravekart.foodordering.repository;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.cravekart.foodordering.entity.Restaurant;
import com.cravekart.foodordering.enums.RestaurantStatus;

public interface RestaurantRepository extends JpaRepository<Restaurant, Long> {


    List<Restaurant> findByStatus(RestaurantStatus status);

    List<Restaurant> findByLocationContainingIgnoreCase(String location);

    List<Restaurant> findByLocationContainingIgnoreCaseAndStatus(
            String location,
            RestaurantStatus status
    );
    
    Page<Restaurant> findByStatus(RestaurantStatus status, Pageable pageable);

    Page<Restaurant> findByLocationContainingIgnoreCaseAndStatus(
            String location,
            RestaurantStatus status,
            Pageable pageable
    );
}
