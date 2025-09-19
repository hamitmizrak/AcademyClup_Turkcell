package com.hamitmizrak.academyclup_turkcell.dto;

import lombok.Data;

@Data
public class CategoryResponse {
    private String id;
    private String name;
    private String description;
    private String slug;
    private String createdAt;
    private String updatedAt;
}
