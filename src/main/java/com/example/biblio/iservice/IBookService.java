package com.example.biblio.iservice;

import com.example.biblio.entity.Book;
import java.util.List;

public interface IBookService {

    // Créer un livre
    Book create(Book book);

    // Modifier un livre
    Book update(Long id, Book book);

    // Récupérer un livre par son id
    Book getById(Long id);

    // Supprimer un livre
    void delete(Long id);

    // Rechercher un livre par son titre
    List<Book> searchByTitle(String title);
}
