// Book.java
package com.example.graphql.model;

/**
 * Einfaches Book-Model. Author wird als Objekt gehalten.
 */
public class Book {
    private final String id;
    private final String name;
    private final Author author;

    public Book(String id, String name, Author author) {
        this.id = id;
        this.name = name;
        this.author = author;
    }
    public String getId() { return id; }
    public String getName() { return name; }
    public Author getAuthor() { return author; }
}
