package com.librarymanagement.book.mapper;

import com.librarymanagement.book.dto.response.InventoryResponse;
import com.librarymanagement.book.entity.Book;
import org.springframework.stereotype.Component;

@Component
public class InventoryMapper {


    public InventoryResponse toResponse(Book book){

        return new InventoryResponse(
                book.getId(),
                book.getIsbn(),
                book.getTitle(),
                book.getTotalCopies(),
                book.getAvailableCopies(),
                book.getTotalCopies() - book.getAvailableCopies(),
                book.getAvailableCopies() > 0
        );
    }
}
