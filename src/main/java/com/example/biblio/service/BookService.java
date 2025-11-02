package com.example.biblio.service;

import com.example.biblio.entity.Book;
import com.example.biblio.exception.ResourceNotFoundException;
import com.example.biblio.iservice.IBookService;
import com.example.biblio.repository.BookRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service  // Indique à Spring que cette classe contient la logique métier
public class BookService implements IBookService {

    private final BookRepository repo;

    // Injection du repository via le constructeur
    public BookService(BookRepository repo) {
        this.repo = repo;
    }

    @Override
    public Book create(Book book) {
        return repo.save(book); // sauvegarde le livre dans la base
    }

    @Override
    public Book update(Long id, Book book) {
        Book existing = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Livre introuvable"));
        existing.setTitle(book.getTitle());
        existing.setAuthor(book.getAuthor());
        existing.setAvailable(book.isAvailable());
        return repo.save(existing);
    }

    @Override
    public Book getById(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Livre introuvable"));
    }

    @Override
    public void delete(Long id) {
        repo.deleteById(id);
    }

    @Override
    public List<Book> searchByTitle(String title) {
        return repo.findByTitleContainingIgnoreCase(title);
    }
}
