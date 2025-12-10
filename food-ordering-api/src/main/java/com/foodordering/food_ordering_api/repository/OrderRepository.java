package com.foodordering.food_ordering_api.repository;

import com.foodordering.food_ordering_api.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Long> {
    // Empty muna, sapat na ang default methods ng JpaRepository
}