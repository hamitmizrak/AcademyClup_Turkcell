package com.hamitmizrak.academyclup_turkcell.controller;

import com.hamitmizrak.academyclup_turkcell.dto.CategoryCreateRequest;
import com.hamitmizrak.academyclup_turkcell.dto.CategoryResponse;
import com.hamitmizrak.academyclup_turkcell.dto.CategoryUpdateRequest;
import com.hamitmizrak.academyclup_turkcell.mapping.CategoryMapper;
import com.hamitmizrak.academyclup_turkcell.service.BlogCategoryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/categories")
@RequiredArgsConstructor
@Validated
public class BlogCategoryController {

    private final BlogCategoryService service;

    @GetMapping
    public Page<CategoryResponse> list(@RequestParam(defaultValue = "0") int page,
                                       @RequestParam(defaultValue = "10") int size,
                                       @RequestParam(required = false) String sort,
                                       @RequestParam(defaultValue = "desc") String dir) {
        // DÜZELTME: map(CategoryMapper::toResponse)
        return service.list(page, size, sort, dir).map(CategoryMapper::toResponse);
    }

    @PostMapping
    public CategoryResponse create(@Valid @RequestBody CategoryCreateRequest req) {
        var saved = service.create(req.getName(), req.getDescription());
        return CategoryMapper.toResponse(saved);
    }

    @GetMapping("/{id}")
    public CategoryResponse get(@PathVariable String id) {
        var cat = service.get(id)
                .orElseThrow(() -> new IllegalArgumentException("Category not found: " + id));
        return CategoryMapper.toResponse(cat);
    }

    @PutMapping("/{id}")
    public CategoryResponse update(@PathVariable String id, @RequestBody CategoryUpdateRequest req) {
        var saved = service.update(id, req.getName(), req.getDescription());
        return CategoryMapper.toResponse(saved);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
