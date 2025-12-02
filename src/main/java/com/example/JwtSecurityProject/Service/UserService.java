package com.example.JwtSecurityProject.Service;

import com.example.JwtSecurityProject.Configuration.JwtUtils;
import com.example.JwtSecurityProject.DTO.AuthResponse;
import com.example.JwtSecurityProject.DTO.UserDTO;
import com.example.JwtSecurityProject.Entity.User;
import com.example.JwtSecurityProject.Exception.InvalidCredentialsException;
import com.example.JwtSecurityProject.Exception.UserAlreadyExist;
import com.example.JwtSecurityProject.Exception.UserNotFound;
import com.example.JwtSecurityProject.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtUtils jwtUtils;

    public UserDTO registerUser(UserDTO userDTO) {
        log.info("Attempting to register user with email: {}", userDTO.getEmail());

        if (userRepository.findByEmail(userDTO.getEmail()).isPresent()) {
            log.warn("Registration failed. User already exists with email: {}", userDTO.getEmail());
            throw new UserAlreadyExist("User already registered with email: " + userDTO.getEmail());
        }

        User newUser = User.builder()
                .name(userDTO.getName())
                .email(userDTO.getEmail())
                .mobile(userDTO.getMobile())
                .password(passwordEncoder.encode(userDTO.getPassword()))
                .role("USER")
                .build();
        newUser = userRepository.save(newUser);

        log.info("User registered successfully with email: {}", newUser.getEmail());
        return UserDTO.fromEntity(newUser);
    }

    public AuthResponse loginUser(String email, String password) {
        log.info("Login attempt for email: {}", email);

        try {
            authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(email, password));
            log.info("Authentication successful for email: {}", email);
        } catch (Exception ex) {
            log.error("Authentication failed for email: {}", email);
            throw new InvalidCredentialsException("Invalid User or Password");
        }

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> {
                    log.error("User not found after authentication for email: {}", email);
                    return new UserNotFound("User Not found");
                });

        String role = user.getRole();
        String token = jwtUtils.generateToken(user, role);

        log.info("JWT token generated for user: {}", email);
        return new AuthResponse(token, user.getName());
    }

    public List<UserDTO> getAllUsers() {
        log.info("Fetching all users");
        List<User> users = userRepository.findAll();
        log.info("Total users found: {}", users.size());
        return users.stream().map(UserDTO::fromEntity).collect(Collectors.toList());
    }

    public Optional<UserDTO> getUser(Long id) {
        log.info("Fetching user with ID: {}", id);
        Optional<User> user = userRepository.findById(id);
        if (user.isPresent()) {
            log.info("User found with ID: {}", id);
        } else {
            log.warn("User not found with ID: {}", id);
        }
        return user.map(UserDTO::fromEntity);
    }
    public Boolean deleteUser(Long id) {
        log.info("Attempting to delete user with ID: {}", id);
        if (userRepository.existsById(id)) {
            userRepository.deleteById(id);
            log.info("User deleted successfully with ID: {}", id);
            return true;
        }
        log.warn("User deletion failed. User not found with ID: {}", id);
        return false;
    }


}
