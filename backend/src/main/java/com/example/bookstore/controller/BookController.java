package com.example.bookstore.controller;

import com.example.bookstore.model.Author;
import com.example.bookstore.model.Book;
import com.example.bookstore.repo.AuthorRepository;
import com.example.bookstore.repo.BookRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController @RequestMapping("/api") @RequiredArgsConstructor
public class BookController {
    private final BookRepository bookRepository;
    private final AuthorRepository authorRepository;

    @GetMapping("/books")
    public List<Book> list(@RequestParam(value="q", required=false) String q){
        return (q==null || q.isBlank()) ? bookRepository.findAll() : bookRepository.findByTitleContainingIgnoreCase(q);
    }

    @GetMapping("/books/{id}")
    public ResponseEntity<Book> get(@PathVariable Long id){
        return bookRepository.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/admin/books")
    public Book create(@RequestBody Book b){
        if (b.getAuthor()!=null && b.getAuthor().getId()!=null) {
            Author a = authorRepository.findById(b.getAuthor().getId()).orElseThrow();
            b.setAuthor(a);
        }
        return bookRepository.save(b);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/admin/books/{id}")
    public ResponseEntity<Book> update(@PathVariable Long id, @RequestBody Book b){
        return bookRepository.findById(id).map(existing -> {
            existing.setTitle(b.getTitle());
            existing.setDescription(b.getDescription());
            existing.setPrice(b.getPrice());
            existing.setStock(b.getStock());
            existing.setImageUrl(b.getImageUrl());
            if (b.getAuthor()!=null && b.getAuthor().getId()!=null) {
                existing.setAuthor(authorRepository.findById(b.getAuthor().getId()).orElse(existing.getAuthor()));
            }
            return ResponseEntity.ok(bookRepository.save(existing));
        }).orElse(ResponseEntity.notFound().build());
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/admin/books/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id){
        if (!bookRepository.existsById(id)) return ResponseEntity.notFound().build();
        bookRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
