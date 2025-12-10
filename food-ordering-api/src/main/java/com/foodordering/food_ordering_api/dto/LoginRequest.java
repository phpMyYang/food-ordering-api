package com.foodordering.food_ordering_api.dto;

import lombok.Data;

@Data
public class LoginRequest {
    private String username;
    private String password;
}
