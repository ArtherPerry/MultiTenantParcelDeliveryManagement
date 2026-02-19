package org.coffeeandcode.parceldeliverymanagement.repositories;

import org.coffeeandcode.parceldeliverymanagement.entities.User;
import org.coffeeandcode.parceldeliverymanagement.entities.UserRole;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    // Login lookup
    Optional<User> findByEmail(String email);

    // Check if email is already taken during registration
    boolean existsByEmail(String email);

    // Find all System Admins (for specialized alerts)
    List<User> findByRole(UserRole role);
}