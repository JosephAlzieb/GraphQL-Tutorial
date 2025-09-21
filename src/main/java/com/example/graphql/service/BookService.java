// BookService.java
package com.example.graphql.service;

import com.example.graphql.model.Author;
import com.example.graphql.model.Book;
import com.example.graphql.repository.BookRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {
    private final BookRepository bookRepo;
    private final AuthorService authorService;

    public BookService(BookRepository bookRepo, AuthorService authorService) {
        this.bookRepo = bookRepo;
        this.authorService = authorService;
    }

    public List<Book> findAll() { return bookRepo.findAll(); }

    public Book findById(String id) { return bookRepo.findById(id); }

    public List<Book> findByAuthorId(String authorId) { return bookRepo.findByAuthorId(authorId); }

    /**
     * Erstellt ein Book; prüft, ob Author existiert.
     * Wir werfen eine IllegalArgumentException bei fehlendem Author.
     */
    public Book createBook(String id, String name, String authorId) {
        Author author = authorService.findById(authorId);
        if (author == null) {
            throw new IllegalArgumentException("Author with id " + authorId + " not found");
        }
        Book book = new Book(id, name, author);
        bookRepo.save(book);
        return book;
    }
}
