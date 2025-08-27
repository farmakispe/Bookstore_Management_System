package com.example.bookstore.dto;

import java.util.List;
public record CartItem(Long bookId, int quantity) {}
public record CreateOrderRequest(List<CartItem> items) {}
