// AuthorController.java
package com.example.graphql.controller;

import com.example.graphql.model.AddAuthorInput;
import com.example.graphql.model.Author;
import com.example.graphql.service.AuthorService;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import java.util.List;

/**
 * GraphQL-Resolver für Author-bezogene Queries und Mutations.
 */
@Controller
public class AuthorController {

    private final AuthorService service;

    public AuthorController(AuthorService service) {
        this.service = service;
    }

    @QueryMapping
    public List<Author> authors() {
        return service.findAll();
    }

    @QueryMapping
    public Author authorById(@Argument String id) {
        return service.findById(id);
    }

    @QueryMapping
    public List<Author> authorsByCountry(@Argument String countryName) {
        return service.findByCountryName(countryName);
    }

    @MutationMapping
    public Author addAuthor(@Argument AddAuthorInput input) {
        return service.createAuthor(input.id(), input.name(), input.countryId(), input.countryName());
    }
}
