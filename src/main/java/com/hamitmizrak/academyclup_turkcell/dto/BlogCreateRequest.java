package com.hamitmizrak.academyclup_turkcell.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.List;

@Data
public class BlogCreateRequest {
    @NotBlank
    private String title;

    private String content;

    @NotBlank
    private String categoryId; // String ObjectId
    private List<String> tags;

    @NotNull
    private Boolean published;
}
