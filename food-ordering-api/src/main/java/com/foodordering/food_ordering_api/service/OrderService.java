package com.foodordering.food_ordering_api.service;

import com.foodordering.food_ordering_api.dto.OrderItemDto;
import com.foodordering.food_ordering_api.dto.OrderRequest;
import com.foodordering.food_ordering_api.model.*;
import com.foodordering.food_ordering_api.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
public class OrderService {
    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private UserRepository userRepository;

    @Transactional // Importante: Kapag nag-fail ang isang part, i-rollback lahat (walang masasave)
    public Order placeOrder(String username, OrderRequest request) {

        // 1. Get User
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        // 2. Create Order Object
        Order order = new Order();
        order.setUser(user);
        order.setStatus(OrderStatus.PENDING);

        List<OrderItem> orderItems = new ArrayList<>();
        double totalAmount = 0.0;

        // 3. Loop sa lahat ng items na inorder
        for (OrderItemDto itemDto : request.getItems()) {
            Product product = productRepository.findById(itemDto.getProductId())
                    .orElseThrow(() -> new RuntimeException("Product not found"));

            // INVENTORY CHECK: May stock pa ba?
            if (product.getStock() < itemDto.getQuantity()) {
                throw new RuntimeException("Out of Stock: " + product.getName());
            }

            // Bawasan ang Stock
            product.setStock(product.getStock() - itemDto.getQuantity());
            productRepository.save(product);

            // Create OrderItem
            OrderItem orderItem = new OrderItem();
            orderItem.setProduct(product);
            orderItem.setOrder(order);
            orderItem.setQuantity(itemDto.getQuantity());
            orderItem.setSubtotal(product.getPrice() * itemDto.getQuantity());

            orderItems.add(orderItem);
            totalAmount += orderItem.getSubtotal();
        }

        // 4. Finalize Order details
        order.setOrderItems(orderItems);
        order.setTotalAmount(totalAmount);

        // 5. Save to Database (Cascade na ito sa OrderItems)
        return orderRepository.save(order);
    }

    @Transactional // Idagdag ito para safe ang database changes
    public Order updateOrderStatus(Long orderId, String status) {
        // 1. Hanapin ang Order
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));

        // 2. Validate at Convert Status
        OrderStatus newStatus;
        try {
            newStatus = OrderStatus.valueOf(status.toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new RuntimeException("Invalid Status! Use: PENDING, PREPARING, ON_DELIVERY, DELIVERED, CANCELLED");
        }

        // --- CHALLENGE LOGIC START ---

        // Check kung ang new status ay CANCELLED at kung hindi pa ito cancelled dati (para iwas doble balik)
        if (newStatus == OrderStatus.CANCELLED && order.getStatus() != OrderStatus.CANCELLED) {

            // I-loop lahat ng items sa order na 'yon
            for (OrderItem item : order.getOrderItems()) {
                Product product = item.getProduct();

                // Logic: Current Stock + Cancelled Quantity
                int restoredStock = product.getStock() + item.getQuantity();
                product.setStock(restoredStock);

                // Save updated product stock
                productRepository.save(product);
            }
        }
        // --- CHALLENGE LOGIC END ---

        // 3. Update Order Status at Save
        order.setStatus(newStatus);
        return orderRepository.save(order);
    }
}
