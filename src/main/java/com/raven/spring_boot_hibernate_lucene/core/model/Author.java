package com.raven.spring_boot_hibernate_lucene.core.model;

import com.raven.spring_boot_hibernate_lucene.common.model.Ulid;
import jakarta.persistence.*;
import org.hibernate.search.engine.backend.types.Sortable;
import org.hibernate.search.mapper.pojo.mapping.definition.annotation.FullTextField;
import org.hibernate.search.mapper.pojo.mapping.definition.annotation.Indexed;
import org.hibernate.search.mapper.pojo.mapping.definition.annotation.KeywordField;

@Entity
@Table(name = "author")
@Indexed
public class Author {
    @Id
    @Ulid
    @Column(name = "ID", unique = true, nullable = false, length = 40)
    private String id;

    @FullTextField
    @KeywordField(name = "author_name", sortable = Sortable.YES)
    @Column(name = "author_name", length = 120)
    private String authorName;

    @FullTextField
    @KeywordField(name = "author_phone", sortable = Sortable.YES)
    @Column(length = 15)
    private String phone;

    @FullTextField
    @KeywordField(name = "author_email", sortable = Sortable.YES)
    @Column(length = 120)
    private String email;

    public Author() {
    }

    public Author(String id, String authorName, String phone, String email) {
        this.id = id;
        this.authorName = authorName;
        this.phone = phone;
        this.email = email;
    }

    public String getId() {
        return id;
    }

    public Author setId(String id) {
        this.id = id;
        return this;
    }

    public String getAuthorName() {
        return authorName;
    }

    public Author setAuthorName(String authorName) {
        this.authorName = authorName;
        return this;
    }

    public String getPhone() {
        return phone;
    }

    public Author setPhone(String phone) {
        this.phone = phone;
        return this;
    }

    public String getEmail() {
        return email;
    }

    public Author setEmail(String email) {
        this.email = email;
        return this;
    }

    @Override
    public String toString() {
        return "Author{" +
                "id='" + id + '\'' +
                ", authorName='" + authorName + '\'' +
                ", phone='" + phone + '\'' +
                ", email='" + email + '\'' +
                '}';
    }
}
