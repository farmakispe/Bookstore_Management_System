package com.example.bookstore.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.bookstore.model.Book;
import java.util.Optional;
import java.util.List;

public interface BookRepository extends JpaRepository<Book, Long> {
    
    List<Book> findByTitleContainingIgnoreCase(String q);
}
