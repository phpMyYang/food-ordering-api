package com.foodordering.food_ordering_api.repository;

import com.foodordering.food_ordering_api.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
    // Empty muna, JpaRepository na bahala sa basic SQL
}