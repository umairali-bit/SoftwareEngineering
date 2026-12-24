package com.librarymanagement.book.controller;


import com.librarymanagement.book.dto.request.InventoryRequest;
import com.librarymanagement.book.dto.response.BookResponse;
import com.librarymanagement.book.dto.response.InventoryResponse;
import com.librarymanagement.book.service.InventoryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/books")
public class InventoryController {

    private final InventoryService inventoryService;

    @PatchMapping("/{id}/inventory/add")
    public ResponseEntity<InventoryResponse> addCopies (
            @PathVariable Long id,
            @Valid @RequestBody InventoryRequest request
    ) {
        InventoryResponse resp = inventoryService.addCopies(id, request);
        return ResponseEntity.ok().body(resp);
    }

    @PatchMapping("/{id}/inventory/remove")
    public ResponseEntity<InventoryResponse> removeCopies (
            @PathVariable Long id,
            @Valid @RequestBody InventoryRequest request
    ) {
        InventoryResponse resp = inventoryService.removeCopies(id, request);
        return ResponseEntity.ok().body(resp);
    }

    @GetMapping("{id}/inventory")
    public ResponseEntity<InventoryResponse> getInventory (
            @PathVariable Long id
    ) {
        InventoryResponse resp = inventoryService.getInventory(id);
        return ResponseEntity.ok().body(resp);
    }

    @PatchMapping("{id}/inventory/borrow")
    public ResponseEntity<InventoryResponse> borrowInventory (
            @PathVariable Long id,
            @Valid @RequestBody InventoryRequest request
    ) {
        InventoryResponse resp = inventoryService.borrowCopies(id, request);
        return ResponseEntity.ok().body(resp);
    }

    @PatchMapping("/{id}/inventory/return")
    public ResponseEntity<InventoryResponse> returnInventory (
            @PathVariable Long id,
            @Valid @RequestBody InventoryRequest request
    ) {
        InventoryResponse resp = inventoryService.returnCopies(id, request);
        return ResponseEntity.ok().body(resp);
    }




}
