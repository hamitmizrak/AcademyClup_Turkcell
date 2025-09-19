package com.hamitmizrak.academyclup_turkcell.controller;

import com.hamitmizrak.academyclup_turkcell.dto.*;
import com.hamitmizrak.academyclup_turkcell.mapping.BlogMapper;
import com.hamitmizrak.academyclup_turkcell.mapping.CategoryMapper;
import com.hamitmizrak.academyclup_turkcell.model.Blog;
import com.hamitmizrak.academyclup_turkcell.service.BlogService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.bson.Document;
import org.springframework.data.domain.Slice;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/blogs")
@RequiredArgsConstructor
@Validated
public class BlogController {

    private final BlogService service;

    // localhost:8080/api/blogs/
    @GetMapping
    public SliceResponse<BlogResponse> listBasic(@RequestParam(required = false) String q,
                                                 @RequestParam(required = false) String categoryId,
                                                 @RequestParam(required = false) Boolean published,
                                                 @RequestParam(defaultValue = "0") int page,
                                                 @RequestParam(defaultValue = "10") int size) {
        Slice<Blog> slice = service.listBasic(q, categoryId, published, page, size);
        var resp = new SliceResponse<BlogResponse>();
        resp.setItems(slice.getContent().stream().map(BlogMapper::toResponse).toList());
        resp.setPage(page);
        resp.setSize(size);
        resp.setHasNext(slice.hasNext());
        return resp;
    }

    // localhost:8080/api/blogs/with-category
    @GetMapping("/with-category")
    public SliceResponse<BlogWithCategoryResponse> listWithCategory(@RequestParam(required = false) String q,
                                                                    @RequestParam(required = false) String categoryId,
                                                                    @RequestParam(required = false) Boolean published,
                                                                    @RequestParam(defaultValue = "0") int page,
                                                                    @RequestParam(defaultValue = "10") int size) {
        var slice = service.listWithCategory(q, categoryId, published, page, size);
        var items = slice.items().stream().map(this::mapLookupDoc).toList();
        var resp = new SliceResponse<BlogWithCategoryResponse>();
        resp.setItems(items);
        resp.setPage(page);
        resp.setSize(size);
        resp.setHasNext(slice.hasNext());
        return resp;
    }

    @PostMapping
    public BlogResponse create(@Valid @RequestBody BlogCreateRequest req) {
        Blog b = Blog.builder()
                .title(req.getTitle())
                .content(req.getContent())
                .categoryId(req.getCategoryId())
                .tags(req.getTags())
                .published(req.getPublished())
                .build();
        return BlogMapper.toResponse(service.create(b));
    }

    @GetMapping("/{id}")
    public BlogResponse get(@PathVariable String id) {
        return BlogMapper.toResponse(service.getById(id));
    }

    @GetMapping("/slug/{slug}")
    public BlogResponse getBySlug(@PathVariable String slug) {
        return BlogMapper.toResponse(service.getBySlug(slug));
    }

    @PutMapping("/{id}")
    public BlogResponse update(@PathVariable String id, @RequestBody BlogUpdateRequest req) {
        Blog patch = Blog.builder()
                .title(req.getTitle())
                .content(req.getContent())
                .categoryId(req.getCategoryId())
                .tags(req.getTags())
                .published(req.getPublished())
                .build();
        return BlogMapper.toResponse(service.update(id, patch));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

    // ---- Lookup dökümanını DTO'ya çeviren yardımcı ----
    @SuppressWarnings("unchecked")
    private BlogWithCategoryResponse mapLookupDoc(Document d) {
        // Blog alanları
        Blog b = new Blog();
        b.setId(d.getObjectId("_id").toHexString());
        b.setSlug(d.getString("slug"));
        b.setTitle(d.getString("title"));
        b.setContent(d.getString("content"));
        b.setCategoryId(d.getObjectId("categoryId").toHexString());
        b.setTags((List<String>) d.get("tags"));
        b.setPublished((Boolean) d.get("published"));

        // Category (lookup sonucu array gelir)
        List<Document> cats = (List<Document>) d.get("category");
        CategoryResponse cr = null;
        if (cats != null && !cats.isEmpty()) {
            var cdoc = cats.get(0);
            var c = new com.hamitmizrak.academyclup_turkcell.model.BlogCategory();
            c.setId(cdoc.getObjectId("_id").toHexString());
            c.setName(cdoc.getString("name"));
            c.setDescription(cdoc.getString("description"));
            c.setSlug(cdoc.getString("slug"));
            cr = CategoryMapper.toResponse(c);
        }
        return BlogMapper.toResponseWithCategory(b, cr);
    }
}
