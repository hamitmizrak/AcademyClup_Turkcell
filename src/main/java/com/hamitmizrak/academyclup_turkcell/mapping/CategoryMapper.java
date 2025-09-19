package com.hamitmizrak.academyclup_turkcell.mapping;


import com.hamitmizrak.academyclup_turkcell.dto.CategoryResponse;
import com.hamitmizrak.academyclup_turkcell.model.BlogCategory;

import java.time.ZoneOffset;

public class CategoryMapper {
    public static CategoryResponse toResponse(BlogCategory c){
        if (c == null) return null;
        var dto = new CategoryResponse();
        dto.setId(c.getId());
        dto.setName(c.getName());
        dto.setDescription(c.getDescription());
        dto.setSlug(c.getSlug());
        dto.setCreatedAt(c.getCreatedAt() == null ? null : c.getCreatedAt().atOffset(ZoneOffset.UTC).toString());
        dto.setUpdatedAt(c.getUpdatedAt() == null ? null : c.getUpdatedAt().atOffset(ZoneOffset.UTC).toString());
        return dto;
    }
}
