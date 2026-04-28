package com.api.userapi.service;

import com.api.userapi.dto.UserRequestDTO;
import com.api.userapi.dto.UserResponseDTO;
import com.api.userapi.exception.UserAlreadyExistsException;
import com.api.userapi.model.User;
import com.api.userapi.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.regex.Pattern;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    private static final String EMAIL_PATTERN = "^[A-Za-z0-9+_.-]+@(.+)$";

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public UserResponseDTO registerUser(UserRequestDTO request) {
        validateRequest(request);

        if (userRepository.existsByEmail(request.getEmail())) {
            throw new UserAlreadyExistsException("The email '" + request.getEmail() + "' is already in use.");
        }

        // Mapping DTO to Entity
        User user = new User();
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));

        User savedUser = userRepository.save(user);

        // Mapping Entity to Response DTO
        return new UserResponseDTO(savedUser.getId(), savedUser.getEmail());
    }

    public Optional<UserResponseDTO> loginUser(UserRequestDTO request) {
        Optional<User> userOpt = userRepository.findByEmail(request.getEmail());

        if (userOpt.isPresent()) {
            User user = userOpt.get();
            if (passwordEncoder.matches(request.getPassword(), user.getPassword())) {
                return Optional.of(new UserResponseDTO(user.getId(), user.getEmail()));
            }
        }
        return Optional.empty();
    }

    public boolean existsByEmail(String email) {
        return userRepository.existsByEmail(email);
    }

    private void validateRequest(UserRequestDTO request) {
        if (request.getEmail() == null || request.getEmail().trim().isEmpty()) {
            throw new IllegalArgumentException("Email is required.");
        }
        if (!Pattern.matches(EMAIL_PATTERN, request.getEmail())) {
            throw new IllegalArgumentException("Invalid email format.");
        }
        if (request.getPassword() == null || request.getPassword().length() < 8) {
            throw new IllegalArgumentException("Password must be at least 8 characters long.");
        }
    }
}
