package com.jobzy.service;

import com.jobzy.dto.request.LoginRequest;
import com.jobzy.dto.request.RegisterRequest;
import com.jobzy.dto.response.AuthResponse;
import com.jobzy.model.User;
import com.jobzy.repository.UserRepository;
import com.jobzy.security.JwtTokenProvider;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

  @Autowired
  private UserRepository userRepository;

  @Autowired
  private PasswordEncoder passwordEncoder;

  @Autowired
  private JwtTokenProvider jwtTokenProvider;

  @Autowired
  private AuthenticationManager authenticationManager;

  public AuthResponse register(RegisterRequest request) {
    // Check if user already exists
    if (userRepository.existsByEmail(request.getEmail())) {
      throw new RuntimeException("Email already in use");
    }

    // Create new user
    User user = new User();
    user.setEmail(request.getEmail());
    user.setPassword(passwordEncoder.encode(request.getPassword()));
    user.setFirstName(request.getFirstName());
    user.setLastName(request.getLastName());
    user.setRole("USER");

    User savedUser = userRepository.save(user);

    // Generate JWT token
    UserDetails userDetails = org.springframework.security.core.userdetails.User.builder()
        .username(savedUser.getEmail())
        .password(savedUser.getPassword())
        .roles(savedUser.getRole())
        .build();

    String token = jwtTokenProvider.generateToken(userDetails);

    return new AuthResponse(
        token,
        savedUser.getId(),
        savedUser.getEmail(),
        savedUser.getFirstName(),
        savedUser.getLastName(),
        savedUser.getRole());
  }

  public AuthResponse login(LoginRequest request) {
    // Authenticate user
    Authentication authentication = authenticationManager.authenticate(
        new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword()));

    // Get user details
    User user = userRepository.findByEmail(request.getEmail())
        .orElseThrow(() -> new RuntimeException("User not found"));

    // Generate token
    UserDetails userDetails = (UserDetails) authentication.getPrincipal();
    String token = jwtTokenProvider.generateToken(userDetails);

    return new AuthResponse(
        token,
        user.getId(),
        user.getEmail(),
        user.getFirstName(),
        user.getLastName(),
        user.getRole());
  }

  public User getCurrentUser(String email) {
    return userRepository.findByEmail(email)
        .orElseThrow(() -> new RuntimeException("User not found"));
  }
}
