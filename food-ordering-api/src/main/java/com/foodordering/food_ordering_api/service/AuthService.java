package com.foodordering.food_ordering_api.service;

import com.foodordering.food_ordering_api.dto.RegisterRequest;
import com.foodordering.food_ordering_api.model.Role;
import com.foodordering.food_ordering_api.model.User;
import com.foodordering.food_ordering_api.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import com.foodordering.food_ordering_api.dto.LoginRequest;

@Service
public class AuthService {
    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public String register(RegisterRequest request) {
        // 1. Check kung existing na ang username
        if (userRepository.existsByUsername(request.getUsername())) {
            throw new RuntimeException("Username is already taken!");
        }

        // 2. Create new User object
        User user = new User();
        user.setUsername(request.getUsername());

        // 3. Encrypt password bago i-save
        user.setPassword(passwordEncoder.encode(request.getPassword()));

        // 4. Default role is CUSTOMER
        user.setRole(Role.CUSTOMER);

        // 5. Save sa database
        userRepository.save(user);

        return "User registered successfully!";
    }

    public String login(LoginRequest request) {
        // 1. Hanapin ang user sa database gamit ang username
        User user = userRepository.findByUsername(request.getUsername())
                .orElseThrow(() -> new RuntimeException("User not found!"));

        // 2. I-compare ang raw password (galing sa request) vs encrypted password (galing sa DB)
        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new RuntimeException("Wrong password!");
        }

        // 3. Kung match, success! (Sa susunod na phase, dito tayo magbibigay ng JWT Token)
        return "Login Successful! Welcome " + user.getUsername();
    }
}
