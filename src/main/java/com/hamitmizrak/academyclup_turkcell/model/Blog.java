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
import org.springframework.data.mongodb.core.mapping.Field;
import org.springframework.data.mongodb.core.mapping.FieldType;

import java.time.Instant;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "blogs")
public class Blog {
    @Id
    private String id; // ObjectId (String olarak erişilir)

    @Indexed(unique = true)
    private String slug;

    @Indexed
    private String title;

    private String content;

    @Field(targetType = FieldType.OBJECT_ID)
    private String categoryId; // $lookup ile eşleşsin diye ObjectId olarak sakla

    private List<String> tags;

    @Indexed
    private Boolean published;

    @CreatedDate
    private Instant createdAt;

    @LastModifiedDate
    private Instant updatedAt;
}
