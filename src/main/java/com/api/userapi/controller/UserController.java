package com.api.userapi.controller;

import com.api.userapi.dto.UserRequestDTO;
import com.api.userapi.dto.UserResponseDTO;
import com.api.userapi.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/register")
    public ResponseEntity<UserResponseDTO> register(@RequestBody UserRequestDTO request) {
        UserResponseDTO response = userService.registerUser(request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @PostMapping("/login")
    public ResponseEntity<Object> login(@RequestBody UserRequestDTO request) {
        if (!userService.existsByEmail(request.getEmail())) {
            Map<String, String> response = new HashMap<>();
            response.put("error", "Not Found");
            response.put("message", "The user with email '" + request.getEmail() + "' does not exist.");
            return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
        }

        Optional<UserResponseDTO> authUser = userService.loginUser(request);

        if (authUser.isPresent()) {
            return new ResponseEntity<>(authUser.get(), HttpStatus.OK);
        } else {
            Map<String, String> response = new HashMap<>();
            response.put("error", "Unauthorized");
            response.put("message", "Authentication error: Incorrect password.");
            return new ResponseEntity<>(response, HttpStatus.UNAUTHORIZED);
        }
    }
}
