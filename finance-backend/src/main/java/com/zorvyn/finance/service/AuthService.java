package com.zorvyn.finance.service;

import com.zorvyn.finance.dto.JwtResponse;
import com.zorvyn.finance.dto.LoginRequest;
import com.zorvyn.finance.dto.SignupRequest;
import com.zorvyn.finance.model.User;
import com.zorvyn.finance.repository.UserRepo;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AuthService {

    private final UserRepo userRepository;

    public AuthService(UserRepo userRepository) {
        this.userRepository = userRepository;
    }

    public JwtResponse authenticateUser(LoginRequest loginRequest) {
        Optional<User> userOptional = userRepository.findByUsername(loginRequest.getUsername());
        
        if (userOptional.isPresent()) {
            User user = userOptional.get();
            // Since we removed Spring Security, we just do a plain text match.
            // If the database still has BCrypt passwords, this will fail unless reset.
            if (user.getPassword().equals(loginRequest.getPassword())) {
                // Return a dummy token since JWT is removed
                String dummyToken = "dummy-token-for-" + user.getUsername();
                return new JwtResponse(dummyToken, user.getId(), user.getUsername(), user.getRole());
            }
        }
        throw new RuntimeException("Invalid username or password");
    }

    public void registerUser(SignupRequest signUpRequest) {
        if (userRepository.findByUsername(signUpRequest.getUsername()).isPresent()) {
            throw new RuntimeException("Error: Username is already taken!");
        }

        String rawRole = signUpRequest.getRole() != null ? signUpRequest.getRole().toUpperCase() : "VIEWER";
        if (!rawRole.equals("ADMIN") && !rawRole.equals("ANALYST") && !rawRole.equals("VIEWER")) {
            rawRole = "VIEWER"; // Default
        }

        User user = new User(
                null,
                signUpRequest.getUsername(),
                signUpRequest.getPassword(), // Store plain text for now, as requested to remove security
                rawRole
        );

        userRepository.save(user);
    }
}
