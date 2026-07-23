package com.audit.auditframework.service;

import java.math.BigDecimal; // Add this import for balance
import java.time.LocalDateTime;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.audit.auditframework.dto.LoginRequest;
import com.audit.auditframework.dto.UserRegistrationRequest;
import com.audit.auditframework.dto.UserResponse;
import com.audit.auditframework.entity.User;
import com.audit.auditframework.jwt.JwtService;
import com.audit.auditframework.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserService { 

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    public UserResponse registerUser(UserRegistrationRequest request) {
        if (userRepository.existsByUsername(request.getUsername())) {
            throw new RuntimeException("Username already exists!");
        }

        User user = User.builder()
                .username(request.getUsername())
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword())) // Encrypted password
                .mobileNumber(request.getMobileNumber())
                .accountNumber(request.getAccountNumber())
                .bankName(request.getBankName())
                .upiId(request.getUpiId())
                // Set a default balance of 1000.00 for testing, or use request.getBalance() if added to DTO
                .balance(new BigDecimal("1000.00")) 
                .active(true)
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .build();

        User savedUser = userRepository.save(user);
        return mapToUserResponse(savedUser);
    }

    public String loginUser(LoginRequest request) {
        // 1. Authenticate user credentials
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getUsername(),
                        request.getPassword()
                )
        );

        // 2. Extract the UserDetails object from the successful authentication
        UserDetails userDetails = (UserDetails) authentication.getPrincipal();

        // 3. Generate and return the real JWT token
        return jwtService.generateToken(userDetails);
    }

    public UserResponse getUserProfile(String username) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found: " + username));
        
        return mapToUserResponse(user);
    }

    // Properly using the @Builder from your UserResponse DTO
    private UserResponse mapToUserResponse(User user) {
        return UserResponse.builder()
                .id(user.getId())
                .username(user.getUsername())
                .email(user.getEmail())
                .mobileNumber(user.getMobileNumber())
                .bankName(user.getBankName())
                .upiId(user.getUpiId())
                .balance(user.getBalance()) // Map the balance to the response
                .build();
    }
}