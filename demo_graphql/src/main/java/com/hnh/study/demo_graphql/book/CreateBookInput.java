package com.hnh.study.demo_graphql.book;

import java.time.OffsetDateTime;

public record CreateBookInput(
        String name,
        int pageCount,
        Long authorId,
        OffsetDateTime publishedAt
) {
}
