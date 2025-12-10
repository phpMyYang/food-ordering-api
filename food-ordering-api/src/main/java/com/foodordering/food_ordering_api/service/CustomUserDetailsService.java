package com.foodordering.food_ordering_api.service;

import com.foodordering.food_ordering_api.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    @Autowired
    private UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        // 1. Hanapin ang user sa ating Database (gamit ang full package name para iwas lito)
        com.foodordering.food_ordering_api.model.User dbUser = userRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));

        // 2. I-convert papunta sa format na naiintindihan ni Spring Security
        return User.builder()
                .username(dbUser.getUsername())
                .password(dbUser.getPassword()) // Ito yung encrypted password
                .roles(dbUser.getRole().name())
                .build();
    }
}