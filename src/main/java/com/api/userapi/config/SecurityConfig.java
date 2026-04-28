package com.api.userapi.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

/**
 * Security configuration for the User API.
 * Provides password encoding mechanism and basic security settings.
 */
@Configuration
public class SecurityConfig {

    /**
     * Bean for password hashing using BCrypt algorithm.
     * Required by the user registration and login logic.
     */
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    /**
     * Configures the security filter chain to allow public access to our endpoints.
     * This is a basic setup as requested.
     */
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .csrf(AbstractHttpConfigurer::disable) // Disable CSRF for testing convenience
            .authorizeHttpRequests(auth -> auth
                .anyRequest().permitAll() // Allow all requests for this basic exercise
            );
        return http.build();
    }
}
