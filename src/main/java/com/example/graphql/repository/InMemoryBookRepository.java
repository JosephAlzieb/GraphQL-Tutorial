// InMemoryBookRepository.java
package com.example.graphql.repository;

import com.example.graphql.model.Author;
import com.example.graphql.model.Book;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * In-memory Book-Repo. Initialdaten werden in constructor gesetzt.
 * Author-Objekte müssen von AuthorRepository kommen, um Referenzen konsistent zu halten.
 */
@Repository
public class InMemoryBookRepository implements BookRepository {
    private final List<Book> books = new ArrayList<>();

    public InMemoryBookRepository(AuthorRepository authorRepository) {
        // Initialdaten: wir holen Author-Objekte aus dem AuthorRepository
        Author a1 = authorRepository.findById("a1");
        Author a2 = authorRepository.findById("a2");
        Author a3 = authorRepository.findById("a3");

        if (a1 != null) books.add(new Book("b1", "1984", a1));
        if (a1 != null) books.add(new Book("b2", "Animal Farm", a1));
        if (a2 != null) books.add(new Book("b3", "Hitchhiker's Guide", a2));
        if (a3 != null) books.add(new Book("b4", "Foundation", a3));
    }

    @Override
    public List<Book> findAll() {
        return new ArrayList<>(books);
    }

    @Override
    public Book findById(String id) {
        return books.stream().filter(b -> b.getId().equals(id)).findFirst().orElse(null);
    }

    @Override
    public List<Book> findByAuthorId(String authorId) {
        return books.stream().filter(b -> b.getAuthor() != null && b.getAuthor().getId().equals(authorId))
                .collect(Collectors.toList());
    }

    @Override
    public void save(Book book) {
        Book existing = findById(book.getId());
        if (existing != null) books.remove(existing);
        books.add(book);
    }
}
