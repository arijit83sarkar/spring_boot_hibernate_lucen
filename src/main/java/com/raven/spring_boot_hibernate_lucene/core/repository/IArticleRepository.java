package com.raven.spring_boot_hibernate_lucene.core.repository;

import com.raven.spring_boot_hibernate_lucene.core.model.Article;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IArticleRepository extends JpaRepository<Article, String> {
}
