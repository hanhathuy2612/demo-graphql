package com.hnh.study.demo_graphql.author;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AuthorService {
    private final AuthorRepository authorRepository;

    @Transactional(readOnly = true)
    public AuthorDTO getById(Long id) {
        return authorRepository.findById(id)
                .map(AuthorDTO::from)
                .orElse(null);
    }

    @Transactional
    public AuthorDTO createAuthor(AuthorDTO authorDTO) {
        Author author = Author.createNew(authorDTO);
        author = authorRepository.save(author);
        return AuthorDTO.from(author);
    }

    @Transactional(readOnly = true)
    public List<AuthorDTO> getAll() {
        return authorRepository.findAll().stream()
                .map(AuthorDTO::from)
                .toList();
    }
}
