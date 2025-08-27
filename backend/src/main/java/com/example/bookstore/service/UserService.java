package com.example.bookstore.service;

import com.example.bookstore.model.Role;
import com.example.bookstore.model.User;
import com.example.bookstore.repo.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.Optional;
import java.util.Set;

@Service @RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public User register(String username, String rawPassword, String email, boolean admin){
        User u = User.builder()
                .username(username)
                .password(passwordEncoder.encode(rawPassword))
                .email(email)
                .roles(admin ? Set.of(Role.USER, Role.ADMIN) : Set.of(Role.USER))
                .build();
        return userRepository.save(u);
    }

    public Optional<User> findByUsername(String username){ return userRepository.findByUsername(username); }
}
