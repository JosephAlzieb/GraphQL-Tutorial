// InMemoryArticleRepository.java
package com.example.graphql.repository;

import com.example.graphql.model.Article;
import com.example.graphql.model.Author;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * In-memory Article-Repo mit Beispiel-Daten.
 */
@Repository
public class InMemoryArticleRepository implements ArticleRepository {
    private final List<Article> articles = new ArrayList<>();

    public InMemoryArticleRepository(AuthorRepository authorRepository) {
        Author a1 = authorRepository.findById("a1");
        Author a2 = authorRepository.findById("a2");

        if (a1 != null) articles.add(new Article("ar1", "Why 1984 still matters", a1));
        if (a2 != null) articles.add(new Article("ar2", "Life, the Universe and Everything", a2));
    }

    @Override
    public List<Article> findAll() {
        return new ArrayList<>(articles);
    }

    @Override
    public Article findById(String id) {
        return articles.stream().filter(a -> a.getId().equals(id)).findFirst().orElse(null);
    }

    @Override
    public List<Article> findByAuthorId(String authorId) {
        return articles.stream().filter(a -> a.getAuthor() != null && a.getAuthor().getId().equals(authorId))
                .collect(Collectors.toList());
    }

    @Override
    public void save(Article article) {
        Article existing = findById(article.getId());
        if (existing != null) articles.remove(existing);
        articles.add(article);
    }
}
