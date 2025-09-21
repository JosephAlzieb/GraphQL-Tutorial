package com.example.graphql.model;

// Input DTO als Record für Einfachheit
    // Wichtig: Getter & Setter
public record AddBookInput (String id, String name, String authorId)  {}
