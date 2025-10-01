package com.hnh.study.demo_graphql.book;

import com.hnh.study.demo_graphql.author.AuthorDTO;
import lombok.Builder;

import java.time.OffsetDateTime;

@Builder
public record BookDTO(
        Long id,
        String name,
        int pageCount,
        OffsetDateTime publishedAt,
        AuthorDTO author
) {
    public static BookDTO from(Book book) {
        return BookDTO.builder()
                .id(book.getId())
                .name(book.getName())
                .pageCount(book.getPageCount())
                .publishedAt(book.getPublishedAt())
                .author(AuthorDTO.from(book.getAuthor()))
                .build();
    }

    public static BookDTO from(CreateBookInput input) {
        return BookDTO.builder()
                .name(input.name())
                .pageCount(input.pageCount())
                .author(AuthorDTO.from(input.authorId()))
                .publishedAt(input.publishedAt())
                .build();
    }
}
