package com.hnh.study.demo_graphql.book;

import org.springframework.data.domain.Sort;

public record PaginationInput(
        int page,
        int size,
        String field,
        Sort.Direction direction
) {
    public PaginationInput() {
        this(0, 20, "id", Sort.Direction.ASC);
    }
}
