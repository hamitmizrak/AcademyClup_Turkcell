package com.hamitmizrak.academyclup_turkcell.dto;

import lombok.Data;

import java.util.List;

@Data
public class SliceResponse<T> {
    private List<T> items;
    private int page;     // 0-based
    private int size;
    private boolean hasNext;
}
