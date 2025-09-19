package com.hamitmizrak.academyclup_turkcell.web;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ApiError {
    private String message;
    private List<String> details;
    private Instant timestamp = Instant.now();
}

