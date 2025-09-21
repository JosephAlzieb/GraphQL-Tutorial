// Article.java
package com.example.graphql.model;

/**
 * Article ähnlich wie Book.
 */
public class Article {
    private final String id;
    private final String name;
    private final Author author;

    public Article(String id, String name, Author author) {
        this.id = id;
        this.name = name;
        this.author = author;
    }
    public String getId() { return id; }
    public String getName() { return name; }
    public Author getAuthor() { return author; }
}
