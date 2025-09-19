package com.hamitmizrak.academyclup_turkcell.dto;

import lombok.Data;

@Data
public class CategoryUpdateRequest {
    private String name;        // optional
    private String description; // optional
}
