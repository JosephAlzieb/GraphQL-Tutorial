// BookRepository.java
package com.example.graphql.repository;

import com.example.graphql.model.Book;

import java.util.List;

public interface BookRepository {
    List<Book> findAll();
    Book findById(String id);
    List<Book> findByAuthorId(String authorId);
    void save(Book book);
}
