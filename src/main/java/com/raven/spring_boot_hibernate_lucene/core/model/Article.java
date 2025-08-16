package com.raven.spring_boot_hibernate_lucene.core.model;

import com.raven.spring_boot_hibernate_lucene.common.model.Ulid;
import jakarta.persistence.*;
import org.hibernate.search.engine.backend.types.Sortable;
import org.hibernate.search.mapper.pojo.mapping.definition.annotation.FullTextField;
import org.hibernate.search.mapper.pojo.mapping.definition.annotation.Indexed;
import org.hibernate.search.mapper.pojo.mapping.definition.annotation.IndexedEmbedded;
import org.hibernate.search.mapper.pojo.mapping.definition.annotation.KeywordField;

import java.io.Serializable;

@Entity
@Table(name = "article")
@Indexed
public class Article implements Serializable {
    @Id
    @Ulid
    @Column(name = "ID", unique = true, nullable = false, length = 40)
    private String id;

    @FullTextField
    @KeywordField(name = "title_sort", sortable = Sortable.YES)
    @Column(name = "title")
    private String title;

    @FullTextField
    @Column(name = "content", columnDefinition = "TEXT")
    private String content;

    @ManyToOne
    private Author author;

    public Article() {
    }

    public Article(String id, String title, String content, Author author) {
        this.id = id;
        this.title = title;
        this.content = content;
        this.author = author;
    }

    public String getId() {
        return id;
    }

    public Article setId(String id) {
        this.id = id;
        return this;
    }

    public String getTitle() {
        return title;
    }

    public Article setTitle(String title) {
        this.title = title;
        return this;
    }

    public String getContent() {
        return content;
    }

    public Article setContent(String content) {
        this.content = content;
        return this;
    }

    public Author getAuthor() {
        return author;
    }

    public Article setAuthor(Author author) {
        this.author = author;
        return this;
    }

    @Override
    public String toString() {
        return "Article{" +
                "id='" + id + '\'' +
                ", title='" + title + '\'' +
                ", content='" + content + '\'' +
                ", author=" + author +
                '}';
    }
}
