package com.hamitmizrak.academyclup_turkcell.service;

import com.hamitmizrak.academyclup_turkcell.model.BlogCategory;
import com.hamitmizrak.academyclup_turkcell.repo.BlogCategoryRepository;
import com.hamitmizrak.academyclup_turkcell.util.SlugUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Objects;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class BlogCategoryService {
    private final BlogCategoryRepository repo;

    public Page<BlogCategory> list(int page, int size, String sort, String dir){
        Sort s = Sort.by(Objects.equals(dir, "desc") ? Sort.Direction.DESC : Sort.Direction.ASC,
                sort == null ? "createdAt" : sort);
        Pageable p = PageRequest.of(page, size, s);
        return repo.findAll(p);
    }

    @Transactional
    public BlogCategory create(String name, String description){
        if (repo.existsByNameIgnoreCase(name)) {
            throw new IllegalArgumentException("Category name already exists: " + name);
        }
        String slug = SlugUtil.toSlug(name);
        if (slug == null || slug.isBlank()) {
            throw new IllegalArgumentException("Invalid slug from name");
        }
        // benzersiz yap
        String base = slug;
        int i = 1;
        while (repo.existsBySlug(slug)) {
            slug = base + "-" + (++i);
        }
        BlogCategory c = BlogCategory.builder()
                .name(name)
                .description(description)
                .slug(slug)
                .build();
        return repo.save(c);
    }

    @Transactional
    public BlogCategory update(String id, String name, String description){
        BlogCategory c = repo.findById(id).orElseThrow(() -> new IllegalArgumentException("Category not found: "+id));
        boolean nameChanged = name != null && !name.isBlank() && !name.equalsIgnoreCase(c.getName());
        if (nameChanged && repo.existsByNameIgnoreCase(name)) {
            throw new IllegalArgumentException("Category name already exists: "+name);
        }
        if (nameChanged) {
            c.setName(name);
            String slug = SlugUtil.toSlug(name);
            String base = slug;
            int i = 1;
            while (repo.existsBySlug(slug) && !Objects.equals(c.getSlug(), slug)) {
                slug = base + "-" + (++i);
            }
            c.setSlug(slug);
        }
        if (description != null) c.setDescription(description);
        return repo.save(c);
    }

    public Optional<BlogCategory> get(String id){
        return repo.findById(id);
    }

    public Optional<BlogCategory> getBySlug(String slug){
        return repo.findBySlug(slug);
    }

    public void delete(String id){
        repo.deleteById(id);
    }
}
