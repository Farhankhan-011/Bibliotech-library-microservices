package com.klu.springmvc.service;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klu.springmvc.model.User;
import com.klu.springmvc.repo.UserRepository;

@Service
public class UserService {

    @Autowired
    private UserRepository repo;
    
    @Autowired
    private JWTService jwtService;

    // =========================
    // SIGNUP
    // =========================

    public Object signupService(User u1) {

        Map<String, Object> response = new HashMap<>();

        try {

            User user = repo.findByUsername(u1.getUsername());

            if (user != null) {

                response.put("code", 501);
                response.put("message", "User already exists");

            } else {

                // Default role
                u1.setRole(1);

                // Save user
                repo.save(u1);

                response.put("code", 200);
                response.put("message", "User Registered Successfully");
            }

            return response;

        } catch (Exception e) {

            response.put("code", 500);
            response.put("message", e.getMessage());

            return response;
        }
    }

    // =========================
    // SIGNIN
    // =========================

    public Object signinService(Map<String, String> u1) {

        Map<String, Object> response = new HashMap<>();

        try {

            // Find user by username
            User user = repo.findByUsername(u1.get("username"));

            // Check username and password
            if (user == null ||
                    !user.getPassword().equals(u1.get("password"))) {

                response.put("code", 501);
                response.put("message", "Authentication Failed");

            } else {

                response.put("code", 200);

                // Generate JWT
                String token = jwtService.generateJWT(
                        u1,
                        user.getRole().toString(),
                        user.getId()
                );

                response.put("jwt", token);
            }

            return response;

        } catch (Exception e) {

            response.put("code", 500);
            response.put("message", e.getMessage());

            return response;
        }
    }
}