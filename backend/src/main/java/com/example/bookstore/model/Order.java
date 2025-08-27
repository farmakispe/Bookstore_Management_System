package com.example.bookstore.model;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;

@Entity @Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
@Table(name = "orders")
public class Order {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(optional=false) private User user;
    private Instant createdAt;
    private BigDecimal total;
    @OneToMany(mappedBy = "orderRef", cascade = CascadeType.ALL)
    private List<OrderItem> items;
    private String status; // e.g. CREATED, PAID, SHIPPED
}
