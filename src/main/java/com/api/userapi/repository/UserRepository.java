package com.api.userapi.repository;

import com.api.userapi.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Repository interface for User entity operations.
 * Allows searching users by email for authentication and validation.
 */
@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    /**
     * Find a user by their unique email.
     * @param email The user's email.
     * @return An Optional containing the User if found.
     */
    Optional<User> findByEmail(String email);

    /**
     * Check if a user exists with a given email.
     * @param email The email to check.
     * @return true if exists, false otherwise.
     */
    boolean existsByEmail(String email);
}
