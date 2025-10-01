package com.hnh.study.demo_graphql.book;

import com.hnh.study.demo_graphql.author.AuthorDTO;
import com.hnh.study.demo_graphql.author.AuthorService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.graphql.data.method.annotation.SchemaMapping;
import org.springframework.stereotype.Controller;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Objects;

@Controller
@RequiredArgsConstructor
public class BookController {
    private final BookService bookService;
    private final AuthorService authorService;

    @QueryMapping
    public BookDTO bookById(@Argument Long id) {
        return bookService.getById(id);
    }

    @QueryMapping
    public List<BookDTO> allBooks() {
        return bookService.getAll();
    }

    @QueryMapping
    public List<BookDTO> booksBySort(@Argument PaginationInput input) {
        Pageable pageable = PageRequest.of(
                input.page(),
                input.size(),
                Objects.nonNull(input.direction()) && Objects.nonNull(input.field()) ? Sort.by(input.direction(), input.field()) : Sort.unsorted()
        );
        return bookService.getPage(pageable);
    }

    @MutationMapping
    public BookDTO createBook(@Argument CreateBookInput input) {
        BookDTO bookDTO = BookDTO.from(input);
        return bookService.createBook(bookDTO);
    }

    @SchemaMapping
    public AuthorDTO author(BookDTO book) {
        return authorService.getById(book.author().id());
    }
}
