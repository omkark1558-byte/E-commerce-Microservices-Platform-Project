package com.ecommerce.ecommerce_app.repository;

import com.ecommerce.ecommerce_app.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    // Login aur user lookup ke liye
    Optional<User> findByEmail(String email);

    // Registration ke waqt check karne ke liye ki email pehle se exist karta hai ya nahi
    boolean existsByEmail(String email);
}