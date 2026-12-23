package com.librarymanagement.book.mapper;


import com.librarymanagement.book.dto.request.CreateBookRequest;
import com.librarymanagement.book.dto.request.UpdateBookRequest;
import com.librarymanagement.book.dto.response.BookResponse;
import com.librarymanagement.book.entity.Book;
import org.springframework.stereotype.Component;

@Component
public class BookMapper {

    public BookResponse toResponse(Book book) {
        return new BookResponse(

                book.getId(),
                book.getIsbn(),
                book.getTitle(),
                book.getAuthor(),
                book.getGenre(),
                book.getPublisher(),
                book.getPublicationYear(),
                book.getTotalCopies(),
                book.getAvailableCopies()

        );
    }

    public Book toEntity(CreateBookRequest request) {

        Book book = new Book();
        book.setIsbn(request.isbnNumber());
        book.setTitle(request.title());
        book.setAuthor(request.author());
        book.setGenre(request.genre());
        book.setPublisher(request.publisher());
        book.setPublicationYear(request.publicationYear());

        return book;



    }

    public void updateEntity(Book book, UpdateBookRequest request) {

        book.setTitle(request.title());
        book.setAuthor(request.author());
        book.setGenre(request.genre());
        book.setPublisher(request.publisher());
        book.setPublicationYear(request.publicationYear());


    }
}
