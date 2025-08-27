package com.example.bookstore.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.bookstore.model.User;
import java.util.Optional;
import java.util.List;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByUsername(String username);
    
}
