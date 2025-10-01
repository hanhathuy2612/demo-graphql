package com.hnh.study.demo_graphql.book;

import com.hnh.study.demo_graphql.author.Author;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.time.OffsetDateTime;

@Table(name = "books")
@Entity
@Getter
@Setter
@SuperBuilder
@NoArgsConstructor
public class Book {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private int pageCount;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "author_id")
    private Author author;

    private OffsetDateTime publishedAt;


    public static Book createNew(BookDTO bookDTO) {
        return Book.builder()
                .name(bookDTO.name())
                .pageCount(bookDTO.pageCount())
                .author(Author.from(bookDTO.author()))
                .publishedAt(OffsetDateTime.now())
                .build();
    }
}
