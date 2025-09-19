package com.hamitmizrak.academyclup_turkcell.repo;

import com.hamitmizrak.academyclup_turkcell.model.Blog;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Slice;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface BlogRepository extends MongoRepository<Blog, String> {
    Optional<Blog> findBySlug(String slug);
    boolean existsBySlug(String slug);

    // Basit sayfalama örnekleri
    Slice<Blog> findByCategoryId(String categoryId, Pageable pageable);
    Slice<Blog> findByPublished(Boolean published, Pageable pageable);
    Slice<Blog> findByTitleContainingIgnoreCaseOrContentContainingIgnoreCase(String q1, String q2, Pageable pageable);
}
