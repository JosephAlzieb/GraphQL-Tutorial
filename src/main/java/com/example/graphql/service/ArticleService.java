// ArticleService.java
package com.example.graphql.service;

import com.example.graphql.model.Article;
import com.example.graphql.model.Author;
import com.example.graphql.repository.ArticleRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ArticleService {
    private final ArticleRepository articleRepo;
    private final AuthorService authorService;

    public ArticleService(ArticleRepository articleRepo, AuthorService authorService) {
        this.articleRepo = articleRepo;
        this.authorService = authorService;
    }

    public List<Article> findAll() { return articleRepo.findAll(); }

    public Article findById(String id) { return articleRepo.findById(id); }

    public List<Article> findByAuthorId(String authorId) { return articleRepo.findByAuthorId(authorId); }

    public Article createArticle(String id, String name, String authorId) {
        Author author = authorService.findById(authorId);
        if (author == null) {
            throw new IllegalArgumentException("Author with id " + authorId + " not found");
        }
        Article article = new Article(id, name, author);
        articleRepo.save(article);
        return article;
    }
}
