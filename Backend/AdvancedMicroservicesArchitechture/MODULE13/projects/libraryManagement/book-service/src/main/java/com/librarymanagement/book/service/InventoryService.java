package com.librarymanagement.book.service;

import com.librarymanagement.book.dto.request.InventoryRequest;
import com.librarymanagement.book.dto.response.InventoryResponse;

public interface InventoryService {

    InventoryResponse addCopies(Long id, InventoryRequest request);
    InventoryResponse removeCopies(Long id, InventoryRequest request);
    InventoryResponse getInventory(Long id);
    InventoryResponse borrowCopies(Long id, InventoryRequest request);
    InventoryResponse returnCopies(Long id, InventoryRequest request);
}
