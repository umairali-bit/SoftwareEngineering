package com.librarymanagement.book.dto.response;

import com.librarymanagement.book.entity.enums.Genre;

public record InventoryResponse(


        Long id,
        String isbnNumber,
        String title,
        Integer totalCopies,
        Integer availableCopies,
        Integer borrowedCopies,
        boolean available


) {
}
