// ArticleController.java
package com.example.graphql.controller;

import com.example.graphql.model.AddArticleInput;
import com.example.graphql.model.Article;
import com.example.graphql.service.ArticleService;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import java.util.List;

/**
 * GraphQL-Resolver für Articles.
 */
@Controller
public class ArticleController {

    private final ArticleService service;

    public ArticleController(ArticleService service) {
        this.service = service;
    }

    @QueryMapping
    public List<Article> articles() {
        return service.findAll();
    }

    @QueryMapping
    public Article articleById(@Argument String id) {
        return service.findById(id);
    }

    @QueryMapping
    public List<Article> articlesByAuthor(@Argument String authorId) {
        return service.findByAuthorId(authorId);
    }

    @MutationMapping
    public Article addArticle(@Argument AddArticleInput input) {
        return service.createArticle(input.id(), input.name(), input.authorId());
    }
}
