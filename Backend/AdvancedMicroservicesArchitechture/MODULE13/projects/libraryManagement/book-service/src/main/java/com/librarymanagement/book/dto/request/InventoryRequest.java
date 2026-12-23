package com.librarymanagement.book.dto.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record InventoryRequest (


        @NotNull
        @Min(1)
        Integer quantity



) {
}
