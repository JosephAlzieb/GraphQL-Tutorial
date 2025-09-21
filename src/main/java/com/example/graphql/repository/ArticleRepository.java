// ArticleRepository.java
package com.example.graphql.repository;

import com.example.graphql.model.Article;

import java.util.List;

public interface ArticleRepository {
    List<Article> findAll();
    Article findById(String id);
    List<Article> findByAuthorId(String authorId);
    void save(Article article);
}
