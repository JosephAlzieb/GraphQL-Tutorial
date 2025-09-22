package com.example.graphql.controller;

import com.example.graphql.model.*;
import com.example.graphql.service.AuthorService;
import com.example.graphql.service.BookService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.graphql.GraphQlTest;
import org.springframework.graphql.test.tester.GraphQlTester;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

import java.util.List;
import java.util.Map;

import static org.mockito.Mockito.when;

@GraphQlTest({BookController.class, AuthorController.class})
class GraphQLControllersTest {

    @Autowired
    private GraphQlTester graphQlTester;

    @MockitoBean
    private AuthorService authorService;

    @MockitoBean
    private BookService bookService;

    @BeforeEach
    void setup() {
        when(bookService.findAll())
                .thenReturn(List.of(new Book("bo1", "TestBook", new Author("au1", "Max", null))));

        when(authorService.findAll())
                .thenReturn(List.of(new Author("au1", "Max", new Country("c1", "Testland"))));

        when(bookService.createBook("b123", "GraphQL Testbuch", "a1")).thenReturn(new Book("b123", "GraphQL Testbuch", new Author("a1", "AuthorName", null)));

        when(authorService.createAuthor("a123", "Tester", "c1", "Testland"))
                .thenReturn(new Author("a123", "Tester", new Country("c1", "Testland")));
    }


    @Test
    void testFindAllBooks() throws Exception {

        graphQlTester.documentName("books")
                .execute()
                .path("books")
                .entityList(Book.class)
                .hasSize(1);
    }

    @Test
    void testAddBook() throws Exception {
        Map<String, Object> input = Map.of(
                "id", "b123",
                "name", "GraphQL Testbuch",
                "authorId", "a1"
        );
        graphQlTester.documentName("addBook")
                .variable("input", input)
                .execute()
                .path("addBook.id").entity(String.class).isEqualTo("b123")
                .path("addBook.name").entity(String.class).isEqualTo("GraphQL Testbuch");
    }

    @Test
    void testFindAllAuthors() throws Exception {
        graphQlTester.documentName("authors")
                .execute()
                .path("authors")
                .entityList(Author.class)
                .hasSizeGreaterThan(0);
    }

    @Test
    void testAddAuthor() throws Exception {
        // Die GraphQL-Input-Variable als Map (wichtig!)
        Map<String, Object> input = Map.of(
                "id", "a123",
                "name", "Tester",
                "countryId", "c1",
                "countryName", "Testland"
        );
        graphQlTester.documentName("addAuthor")
                .variable("input", input)
                .execute()
                .path("addAuthor.name").entity(String.class).isEqualTo("Tester");
    }
}
