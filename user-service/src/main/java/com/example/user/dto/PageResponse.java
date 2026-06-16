package com.example.user.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PageResponse<T> {
    private List<T> data;
    private PageMeta meta;

    public static <T> PageResponse<T> of(List<T> data, long total, int page, int size) {
        return new PageResponse<>(data, new PageMeta(total, page, size));
    }
}
