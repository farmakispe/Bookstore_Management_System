package com.example.bookstore.service;

import com.example.bookstore.dto.CartItem;
import com.example.bookstore.model.*;
import com.example.bookstore.repo.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

@Service @RequiredArgsConstructor
public class OrderService {
    private final BookRepository bookRepository;
    private final OrderRepository orderRepository;

    public Order createOrder(User user, List<CartItem> items){
        List<OrderItem> orderItems = new ArrayList<>();
        BigDecimal total = BigDecimal.ZERO;

        Order order = new Order();
        order.setUser(user);
        order.setCreatedAt(Instant.now());
        order.setStatus("CREATED");

        for (CartItem i : items){
            Book b = bookRepository.findById(i.bookId())
                    .orElseThrow(() -> new IllegalArgumentException("Book not found: "+i.bookId()));
            if (b.getStock() < i.quantity()) throw new IllegalStateException("Insufficient stock for "+b.getTitle());
            OrderItem oi = new OrderItem();
            oi.setBook(b);
            oi.setQuantity(i.quantity());
            oi.setPrice(b.getPrice());
            oi.setOrderRef(order);
            orderItems.add(oi);
            total = total.add(b.getPrice().multiply(BigDecimal.valueOf(i.quantity())));
            b.setStock(b.getStock()-i.quantity());
        }
        order.setItems(orderItems);
        order.setTotal(total);
        return orderRepository.save(order);
    }
}
