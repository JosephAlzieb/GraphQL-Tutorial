package com.example.graphql.model;

// Input DTO (inner class für Einfachheit) — kann separat ausgelagert werden
public record AddAuthorInput (String id, String name, String countryId, String countryName) {}
