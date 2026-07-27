package com.library.bookservice.service;

import com.library.bookservice.dto.BookDto;

import java.util.List;

public interface BookService {

    BookDto saveBook(BookDto bookDto);

    List<BookDto> getAllBooks();

    BookDto getBookById(Long id);

    BookDto updateBook(Long id, BookDto bookDto);

    void deleteBook(Long id);

}