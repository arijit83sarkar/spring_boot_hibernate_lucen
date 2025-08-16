package com.raven.spring_boot_hibernate_lucene.core.repository;

import com.raven.spring_boot_hibernate_lucene.core.model.Author;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IAuthorRepository extends JpaRepository<Author, String> {
}
