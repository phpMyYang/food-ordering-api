package com.foodordering.food_ordering_api.dto;

import lombok.Data;
import java.util.List;

@Data
public class OrderRequest {
    private List<OrderItemDto> items;
}
