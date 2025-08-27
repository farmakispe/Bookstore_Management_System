package com.example.bookstore.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.bookstore.model.Order;
import java.util.Optional;
import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Long> {
    
    
}
