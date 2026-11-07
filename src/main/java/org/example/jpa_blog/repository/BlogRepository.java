package org.example.jpa_blog.repository;

import org.example.jpa_blog.domain.Article;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BlogRepository
        extends JpaRepository<Article,Long> {
}
