package com.hamitmizrak.academyclup_turkcell.dto;

import lombok.Data;

import java.util.List;

@Data
public class BlogResponse {
    private String id;
    private String slug;
    private String title;
    private String content;
    private String categoryId;
    private List<String> tags;
    private Boolean published;
    private String createdAt;
    private String updatedAt;
}