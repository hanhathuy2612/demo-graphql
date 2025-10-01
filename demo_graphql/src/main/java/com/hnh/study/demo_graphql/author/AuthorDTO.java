package com.hnh.study.demo_graphql.author;

import lombok.Builder;

@Builder
public record AuthorDTO(
        Long id,
        String firstName,
        String lastName
) {
    public static AuthorDTO from(Author author) {
        if (author == null) {
            return null;
        }
        return AuthorDTO.builder()
                .id(author.getId())
                .firstName(author.getFirstName())
                .lastName(author.getLastName())
                .build();
    }

    public static AuthorDTO from(Long authorId) {
        if (authorId == null) {
            return null;
        }
        return AuthorDTO.builder()
                .id(authorId)
                .build();
    }
}
