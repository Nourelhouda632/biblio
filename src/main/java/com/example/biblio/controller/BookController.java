package com.example.biblio.controller;

import com.example.biblio.entity.Book;
import com.example.biblio.iservice.IBookService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/books")
public class BookController {
    private final IBookService service;
    public BookController(IBookService service){ this.service = service; }

    @GetMapping
    public List<Book> all() { return service.searchByTitle(""); }

    @GetMapping("/{id}")
    public Book get(@PathVariable Long id) { return service.getById(id); }

    @PostMapping
    public ResponseEntity<Book> create(@RequestBody Book b){
        Book created = service.create(b);
        return ResponseEntity.status(201).body(created);
    }

    @PutMapping("/{id}")
    public Book update(@PathVariable Long id, @RequestBody Book b){ return service.update(id, b); }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id){ service.delete(id); return ResponseEntity.noContent().build(); }

    @GetMapping("/search")
    public List<Book> search(@RequestParam String title){ return service.searchByTitle(title); }
}
