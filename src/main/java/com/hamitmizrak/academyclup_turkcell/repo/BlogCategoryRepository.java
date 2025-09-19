package com.hamitmizrak.academyclup_turkcell.repo;

import com.hamitmizrak.academyclup_turkcell.model.BlogCategory;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface BlogCategoryRepository extends MongoRepository<BlogCategory, String> {
    Optional<BlogCategory> findBySlug(String slug);
    boolean existsByNameIgnoreCase(String name);
    boolean existsBySlug(String slug);
}
