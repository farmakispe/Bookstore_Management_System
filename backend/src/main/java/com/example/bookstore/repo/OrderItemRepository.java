package com.example.bookstore.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.bookstore.model.OrderItem;
import java.util.Optional;
import java.util.List;

public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {
    
    
}
