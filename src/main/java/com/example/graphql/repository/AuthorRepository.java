// AuthorRepository.java
package com.example.graphql.repository;

import com.example.graphql.model.Author;

import java.util.List;

public interface AuthorRepository {
    List<Author> findAll();
    Author findById(String id); // null, falls nicht gefunden
    List<Author> findByCountryName(String countryName);
    void save(Author author);
}