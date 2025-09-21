// BookController.java
package com.example.graphql.controller;

import com.example.graphql.model.AddBookInput;
import com.example.graphql.model.Book;
import com.example.graphql.service.BookService;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import java.util.List;

/**
 * GraphQL-Resolver für Books.
 */
@Controller
public class BookController {

    private final BookService service;

    public BookController(BookService service) {
        this.service = service;
    }

    @QueryMapping
    public List<Book> books() {
        return service.findAll();
    }

    @QueryMapping
    public Book bookById(@Argument String id) {
        return service.findById(id);
    }

    @QueryMapping
    public List<Book> booksByAuthor(@Argument String authorId) {
        return service.findByAuthorId(authorId);
    }

    @MutationMapping
    public Book addBook(@Argument("input") AddBookInput input) {
        return service.createBook(input.id(), input.name(), input.authorId());
    }
}
