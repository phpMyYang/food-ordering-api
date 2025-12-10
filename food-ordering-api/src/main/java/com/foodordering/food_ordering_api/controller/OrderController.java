package com.foodordering.food_ordering_api.controller;

import com.foodordering.food_ordering_api.dto.OrderRequest;
import com.foodordering.food_ordering_api.model.Order;
import com.foodordering.food_ordering_api.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;

@RestController
@RequestMapping("/api/orders")
public class OrderController {
    @Autowired
    private OrderService orderService;

    @PostMapping
    public ResponseEntity<Order> placeOrder(@RequestBody OrderRequest request, Principal principal) {
        // Tanggalin na natin ang try-catch.
        // Hayaan nating ang GlobalExceptionHandler ang sumalo ng errors.

        Order order = orderService.placeOrder(principal.getName(), request);
        return ResponseEntity.ok(order);
    }

    // Example call: PATCH /api/orders/1/status?status=PREPARING
    @PatchMapping("/{id}/status")
    public ResponseEntity<Object> updateStatus(@PathVariable Long id, @RequestParam String status) {
        Order updatedOrder = orderService.updateOrderStatus(id, status);
        return ResponseEntity.ok(updatedOrder);
    }
}
