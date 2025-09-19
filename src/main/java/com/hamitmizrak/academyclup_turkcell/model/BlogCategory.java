package com.hamitmizrak.academyclup_turkcell.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "blogCategories")
public class BlogCategory {
    @Id
    private String id; // ObjectId olarak saklanır (String olarak haritalanır)

    @Indexed(unique = true)
    private String name;

    private String description;

    @Indexed(unique = true)
    private String slug;

    @CreatedDate
    private Instant createdAt;

    @LastModifiedDate
    private Instant updatedAt;
}
