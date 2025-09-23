package com.cs4297.lab.service;

import com.cs4297.lab.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.regex.Pattern;

@Service
public class UserService {
    // for mockito
    private final UserRepository userRepo;

    public UserService(UserRepository userRepo) {
        this.userRepo = userRepo;
    }

    // Create a simple user
    public String createUser(String name, String email) {
        if (!validateEmail(email)) {
            throw new IllegalArgumentException("Invalid email");
        }
        if (userRepo.existsByEmail(email)) {
            throw new IllegalArgumentException("Email already exists");
        }
        userRepo.save(name, email);
        return "User " + name + " with email " + email + " created.";
    }

    // Check for an Email
    public boolean validateEmail(String email) {
        String regex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$";
        return Pattern.matches(regex, email);
    }

}
