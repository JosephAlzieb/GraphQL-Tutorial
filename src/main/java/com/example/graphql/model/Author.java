// Author.java
package com.example.graphql.model;

/**
 * Author hat eine Referenz auf Country.
 */
public class Author {
    private final String id;
    private final String name;
    private final Country country;

    public Author(String id, String name, Country country) {
        this.id = id;
        this.name = name;
        this.country = country;
    }
    public String getId() { return id; }
    public String getName() { return name; }
    public Country getCountry() { return country; }
}
