package com.librarymanagement.book.service.impl;

import com.librarymanagement.book.dto.request.CreateBookRequest;
import com.librarymanagement.book.dto.request.UpdateBookRequest;
import com.librarymanagement.book.dto.response.BookResponse;
import com.librarymanagement.book.entity.Book;
import com.librarymanagement.book.mapper.BookMapper;
import com.librarymanagement.book.repository.BookRepository;
import com.librarymanagement.book.service.BookService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.PageRequest;




@Service
@RequiredArgsConstructor
public class BookServiceImpl implements BookService {


    private final BookRepository bookRepository;
    private final BookMapper bookMapper;

    @Override
    @Transactional
    public BookResponse createBook(CreateBookRequest request) {

        if (bookRepository.existsByIsbn(request.isbnNumber())){
            throw new IllegalArgumentException(
                    "Book with this ISBN number already exists"
            );
        }

        Book book = bookMapper.toEntity(request);

        book.setTotalCopies(request.totalCopies());
        book.setAvailableCopies(request.totalCopies());

        Book savedBook = bookRepository.save(book);


        return bookMapper.toResponse(savedBook);


    }

    @Override
    @Transactional(readOnly = true)
    public BookResponse getBookById(Long id) {

        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Book not found with id: " + id));

        return bookMapper.toResponse(book);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<BookResponse> getAllBooks(
                                    int page,
                                    int size,
                                    String sortBy,
                                    String direction) {

//        Sort sort = Sort.by(Sort.Direction.ASC, "title");

        Sort sort = Sort.by(
                Sort.Direction.fromString(direction), sortBy).and(Sort.by("id"));

        Pageable pageable = PageRequest.of(page, size, sort);

        Page<Book> books = bookRepository.findAll(pageable);

        return books.map(book -> bookMapper.toResponse(book));

    }

    @Override
    @Transactional(readOnly = true)
    public BookResponse getBookByIsbn(String isbn) {

        Book book = bookRepository.findByIsbn(isbn)
                .orElseThrow(() -> new RuntimeException("Book not found with ISBN: " + isbn));


        return bookMapper.toResponse(book);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<BookResponse> getBookByTitle(String title, int page, int size, String sortBy, String direction) {

        Sort sort = Sort.by(
                Sort.Direction.fromString(direction), sortBy).and(Sort.by("id"));

        Pageable pageable = PageRequest.of(page, size, sort);
        Page<Book> books = bookRepository.findByTitleContainingIgnoreCase(title, pageable);



        return books.map(book -> bookMapper.toResponse(book));
    }

    @Override
    @Transactional(readOnly = true)
    public Page<BookResponse> getBookByAuthor(String author, int page, int size, String sortBy, String direction) {

        Sort sort = Sort.by(
                Sort.Direction.fromString(direction), sortBy).and(Sort.by("id"));

        Pageable pageable = PageRequest.of(page, size, sort);

        Page<Book> books = bookRepository.findByAuthorContainingIgnoreCase(author, pageable);

        return books.map(book -> bookMapper.toResponse(book));

    }

    @Override
    @Transactional
    public BookResponse updateBook(Long id, UpdateBookRequest request) {

        Book book = bookRepository.findByIdForUpdate(id)
                .orElseThrow(() -> new RuntimeException("Book not found with id: " + id)
                );
        bookMapper.updateEntity(book, request);

        return bookMapper.toResponse(book);
    }

    @Override
    @Transactional
    public void deleteBook(Long id) {

        Book book = bookRepository.findByIdForUpdate(id)
                .orElseThrow(() -> new RuntimeException("Book not found with id: " + id)
                );

        bookRepository.delete(book);

    }
}
