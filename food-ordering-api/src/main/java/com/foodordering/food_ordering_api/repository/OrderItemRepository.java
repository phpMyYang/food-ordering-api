package com.foodordering.food_ordering_api.repository;

import com.foodordering.food_ordering_api.model.OrderItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {
    // Empty muna din
}