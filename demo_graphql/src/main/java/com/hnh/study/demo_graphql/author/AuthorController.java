package com.hnh.study.demo_graphql.author;

import lombok.RequiredArgsConstructor;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import java.util.List;

@Controller
@RequiredArgsConstructor
public class AuthorController {
    private final AuthorService authorService;

    @MutationMapping
    public AuthorDTO createAuthor(@Argument CreateAuthorInput input) {
        AuthorDTO authorDTO = AuthorDTO.builder()
                .firstName(input.firstName())
                .lastName(input.lastName())
                .build();
        return authorService.createAuthor(authorDTO);
    }

    @QueryMapping
    public AuthorDTO authorById(@Argument Long id) {
        return authorService.getById(id);
    }

    @QueryMapping
    public List<AuthorDTO> allAuthors() {
        return authorService.getAll();
    }
}
