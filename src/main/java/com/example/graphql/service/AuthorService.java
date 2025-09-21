// AuthorService.java
package com.example.graphql.service;

import com.example.graphql.model.Author;
import com.example.graphql.model.Country;
import com.example.graphql.repository.AuthorRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AuthorService {
    private final AuthorRepository repo;

    public AuthorService(AuthorRepository repo) {
        this.repo = repo;
    }

    public List<Author> findAll() { return repo.findAll(); }

    public Author findById(String id) { return repo.findById(id); }

    public List<Author> findByCountryName(String countryName) { return repo.findByCountryName(countryName); }

    /**
     * Legt einen neuen Author an (inkl. Country-Objekt).
     * In real world würde Country als eigenes Aggregate verwaltet werden.
     */
    public Author createAuthor(String id, String name, String countryId, String countryName) {
        Country country = new Country(countryId, countryName);
        Author author = new Author(id, name, country);
        repo.save(author);
        return author;
    }
}
