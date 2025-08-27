package com.example.bookstore.controller;

import com.example.bookstore.dto.CreateOrderRequest;
import com.example.bookstore.model.User;
import com.example.bookstore.repo.UserRepository;
import com.example.bookstore.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController @RequestMapping("/api/orders") @RequiredArgsConstructor
public class OrderController {
    private final OrderService orderService;
    private final UserRepository userRepository;

    @PostMapping
    public ResponseEntity<?> create(@RequestBody CreateOrderRequest req, Authentication auth){
        User u = userRepository.findByUsername(auth.getName()).orElseThrow();
        return ResponseEntity.ok(orderService.createOrder(u, req.items()));
    }
}
