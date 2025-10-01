package com.hnh.study.demo_graphql.author;

import jakarta.persistence.*;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

@Table(name = "authors")
@Entity
@Getter
@Setter
@SuperBuilder
@NoArgsConstructor
public class Author {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String firstName;

    private String lastName;

    public static Author createNew(AuthorDTO authorDTO) {
        return Author.builder()
                .firstName(authorDTO.firstName())
                .lastName(authorDTO.lastName())
                .build();
    }

    public static Author from(AuthorDTO author) {
        if (author == null) {
            return null;
        }
        return Author.builder()
                .id(author.id())
                .firstName(author.firstName())
                .lastName(author.lastName())
                .build();
    }
}
