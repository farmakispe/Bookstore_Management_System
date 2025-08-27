package com.example.bookstore.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.bookstore.model.Author;
import java.util.Optional;
import java.util.List;

public interface AuthorRepository extends JpaRepository<Author, Long> {
    
    
}
