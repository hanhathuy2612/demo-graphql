package com.hnh.study.demo_graphql.book;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Transactional
@Service
@RequiredArgsConstructor
public class BookService {
    private final BookRepository bookRepository;

    @Transactional(readOnly = true)
    public BookDTO getById(Long id) {
        return bookRepository.findById(id)
                .map(BookDTO::from)
                .orElse(null);
    }

    @Transactional(readOnly = true)
    public List<BookDTO> getAll() {
        return bookRepository.findAll().stream()
                .map(BookDTO::from)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<BookDTO> getPage(Pageable pageable) {
        return bookRepository.findAll(pageable).stream()
                .map(BookDTO::from)
                .toList();
    }

    public BookDTO createBook(BookDTO bookDTO) {
        Book book = Book.createNew(bookDTO);
        book = bookRepository.save(book);
        return BookDTO.from(book);
    }
}
