package com.raven.spring_boot_hibernate_lucene.core.service;

import com.raven.spring_boot_hibernate_lucene.core.model.Article;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.hibernate.search.engine.search.query.SearchResult;
import org.hibernate.search.mapper.orm.Search;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class ArticleSearchService {
    @PersistenceContext
    private final EntityManager entityManager;

    @Autowired
    public ArticleSearchService(EntityManager entityManager) {
        this.entityManager = entityManager;
    }

    @Transactional
    public List<Article> searchArticles(String text, int page, int size) {
        SearchResult<Article> result = Search.session(entityManager)
                .search(Article.class)
                .where(f -> f.match()
                        .fields("title", "content", "author.name")
                        .matching(text))
                .sort(f -> f.field("title_sort"))
                .fetch(page * size, size);

        return result.hits();
    }
}
