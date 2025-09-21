// InMemoryAuthorRepository.java
package com.example.graphql.repository;

import com.example.graphql.model.Author;
import com.example.graphql.model.Country;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Einfache In-Memory-Implementierung für Authors.
 * Bei echten Projekten: ersetzen durch JPA-Repository o.Ä.
 */
@Repository
public class InMemoryAuthorRepository implements AuthorRepository {
    private final List<Author> authors = new ArrayList<>();

    public InMemoryAuthorRepository() {
        // Beispiel-Daten: Länder + Autoren
        Country uk = new Country("c1", "United Kingdom");
        Country us = new Country("c2", "United States");

        authors.add(new Author("a1", "George Orwell", uk));
        authors.add(new Author("a2", "Douglas Adams", uk));
        authors.add(new Author("a3", "Isaac Asimov", us));
    }

    @Override
    public List<Author> findAll() {
        return new ArrayList<>(authors);
    }

    @Override
    public Author findById(String id) {
        return authors.stream().filter(a -> a.getId().equals(id)).findFirst().orElse(null);
    }

    @Override
    public List<Author> findByCountryName(String countryName) {
        return authors.stream()
                .filter(a -> a.getCountry() != null && a.getCountry().getName().equalsIgnoreCase(countryName))
                .collect(Collectors.toList());
    }

    @Override
    public void save(Author author) {
        // Einfacher save: replace wenn id existiert, sonst add
        Author existing = findById(author.getId());
        if (existing != null) {
            authors.remove(existing);
        }
        authors.add(author);
    }
}
