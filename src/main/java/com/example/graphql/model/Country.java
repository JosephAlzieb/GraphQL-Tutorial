// Country.java
package com.example.graphql.model;

/**
 * Repräsentiert ein Land. Simpel gehalten.
 */
public class Country {
    private final String id;
    private final String name;

    public Country(String id, String name) {
        this.id = id;
        this.name = name;
    }
    public String getId() { return id; }
    public String getName() { return name; }
}
