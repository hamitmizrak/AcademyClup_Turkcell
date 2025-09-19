package com.hamitmizrak.academyclup_turkcell.dto;

import lombok.Data;

import java.util.List;

@Data
public class BlogUpdateRequest {
    private String title;
    private String content;
    private String categoryId;
    private List<String> tags;
    private Boolean published;
}