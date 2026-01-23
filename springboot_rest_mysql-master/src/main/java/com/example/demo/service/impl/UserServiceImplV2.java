package com.example.demo.service.impl;

import com.example.demo.entity.User;
import com.example.demo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImplV2 {

    @Autowired
    private UserRepository userRepository;

    // ✅ SAVE USER (V2 LOGIC)
    public User saveUser(User user) {

        // Trim & validate name
        if (user.getName() == null || user.getName().trim().isEmpty()) {
            throw new RuntimeException("Name cannot be empty or spaces only");
        }

        // Normalize email
        String email = user.getEmail().trim().toLowerCase();

        // Email format check
        if (!email.matches("^[A-Za-z0-9+_.-]+@(.+)$")) {
            throw new RuntimeException("Invalid email format");
        }

        // Case-insensitive unique email
        userRepository.findByEmail(email)
                .ifPresent(u -> {
                    throw new RuntimeException("Email already exists");
                });

        user.setName(user.getName().trim());
        user.setEmail(email);

        return userRepository.save(user);
    }
}
