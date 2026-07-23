package com.audit.auditframework.service;

import com.audit.auditframework.dto.LoginRequest;
import com.audit.auditframework.dto.UserRegistrationRequest;
import com.audit.auditframework.dto.UserResponse;
import com.audit.auditframework.entity.User;
import com.audit.auditframework.exception.InvalidCredentialsException;
import com.audit.auditframework.exception.ResourceNotFoundException;
import com.audit.auditframework.exception.UserAlreadyExistsException;
import com.audit.auditframework.mapper.UserMapper;
import com.audit.auditframework.repository.UserRepository;

import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    public UserResponse registerUser(UserRegistrationRequest request) {

        if (userRepository.existsByUsername(request.getUsername())) {
            throw new UserAlreadyExistsException("Username already exists.");
        }

        if (userRepository.existsByEmail(request.getEmail())) {
            throw new UserAlreadyExistsException("Email already exists.");
        }

        if (userRepository.existsByMobileNumber(request.getMobileNumber())) {
           throw new UserAlreadyExistsException("Mobile number already exists.");
        }

       if (userRepository.existsByAccountNumber(request.getAccountNumber())) {
            throw new UserAlreadyExistsException("Account number already exists.");
       }

      if (userRepository.existsByUpiId(request.getUpiId())) {
        throw new UserAlreadyExistsException("UPI ID already exists.");
      }

        User user = User.builder()
                .username(request.getUsername())
                .email(request.getEmail())
                .password(request.getPassword()) // BCrypt in Phase 3
                .mobileNumber(request.getMobileNumber())
                .accountNumber(request.getAccountNumber())
                .bankName(request.getBankName())
                .upiId(request.getUpiId())
                .build();

        User savedUser = userRepository.save(user);

        return UserMapper.toResponse(savedUser);
    }

    public String loginUser(LoginRequest request) {

        User user = userRepository.findByUsername(request.getUsername())
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found."));

        if (!user.getPassword().equals(request.getPassword())) {
            throw new InvalidCredentialsException("Invalid username or password.");
        }

        return "Login Successful";
    }

    public UserResponse getUserProfile(String username) {

        User user = userRepository.findByUsername(username)
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found."));

        return UserMapper.toResponse(user);
    }
}