package com.hamitmizrak.academyclup_turkcell.mapping;

import com.hamitmizrak.academyclup_turkcell.dto.BlogResponse;
import com.hamitmizrak.academyclup_turkcell.dto.BlogWithCategoryResponse;
import com.hamitmizrak.academyclup_turkcell.dto.CategoryResponse;
import com.hamitmizrak.academyclup_turkcell.model.Blog;

import java.time.ZoneOffset;

public class BlogMapper {
    public static BlogResponse toResponse(Blog b){
        if (b == null) return null;
        var dto = new BlogResponse();
        dto.setId(b.getId());
        dto.setSlug(b.getSlug());
        dto.setTitle(b.getTitle());
        dto.setContent(b.getContent());
        dto.setCategoryId(b.getCategoryId());
        dto.setTags(b.getTags());
        dto.setPublished(b.getPublished());
        dto.setCreatedAt(b.getCreatedAt() == null ? null : b.getCreatedAt().atOffset(ZoneOffset.UTC).toString());
        dto.setUpdatedAt(b.getUpdatedAt() == null ? null : b.getUpdatedAt().atOffset(ZoneOffset.UTC).toString());
        return dto;
    }

    public static BlogWithCategoryResponse toResponseWithCategory(Blog b, CategoryResponse c){
        var dto = new BlogWithCategoryResponse();
        dto.setId(b.getId());
        dto.setSlug(b.getSlug());
        dto.setTitle(b.getTitle());
        dto.setContent(b.getContent());
        dto.setTags(b.getTags());
        dto.setPublished(b.getPublished());
        dto.setCreatedAt(b.getCreatedAt() == null ? null : b.getCreatedAt().atOffset(ZoneOffset.UTC).toString());
        dto.setUpdatedAt(b.getUpdatedAt() == null ? null : b.getUpdatedAt().atOffset(ZoneOffset.UTC).toString());
        dto.setCategory(c);
        return dto;
    }
}

