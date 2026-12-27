package com.librarymanagement.book.service.impl;

import com.librarymanagement.book.dto.request.InventoryRequest;
import com.librarymanagement.book.dto.response.InventoryResponse;
import com.librarymanagement.book.entity.Book;
import com.librarymanagement.book.mapper.InventoryMapper;
import com.librarymanagement.book.repository.BookRepository;
import com.librarymanagement.book.service.InventoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


@Service
@RequiredArgsConstructor
public class InventoryServiceImpl implements InventoryService {

    private final InventoryMapper inventoryMapper;
    private final BookRepository bookRepository;

    @Override
    @Transactional
    public InventoryResponse addCopies(Long id, InventoryRequest request) {

        Book book = bookRepository.findByIdForUpdate(id).orElseThrow(
                () -> new RuntimeException("Book not found with id: " + id));

        int quantity = request.quantity();

        book.setTotalCopies(book.getTotalCopies() + quantity);

        book.setAvailableCopies(book.getAvailableCopies() + quantity);

        return inventoryMapper.toResponse(book);
    }

    @Override
    @Transactional
    public InventoryResponse removeCopies(Long id, InventoryRequest request) {

        Book book = bookRepository.findByIdForUpdate(id).orElseThrow(
                () -> new RuntimeException("Book not found with id: " + id));

        int quantity = request.quantity();

        if (quantity > book.getAvailableCopies()) {
            throw new IllegalArgumentException("Cannot remove more copies than available");
        }

        book.setTotalCopies(book.getTotalCopies() - quantity);

        book.setAvailableCopies(book.getAvailableCopies() - quantity);


        return inventoryMapper.toResponse(book);
    }

    @Override
    @Transactional(readOnly = true)
    public InventoryResponse getInventory(Long id) {

        Book book = bookRepository.findById(id).orElseThrow(
                () -> new RuntimeException("Book not found with id: " + id));
        return inventoryMapper.toResponse(book);
    }

    @Override
    @Transactional
    public InventoryResponse borrowCopies(Long id, InventoryRequest request) {

//        System.out.println(Thread.currentThread().getName() + " - Attempting to acquire lock");

        Book book = bookRepository.findByIdForUpdate(id).orElseThrow(
                () -> new RuntimeException("Book not found with id: " + id));

//        System.out.println(Thread.currentThread().getName() + " - Lock acquired");

        int quantity = request.quantity();

        if (quantity > book.getAvailableCopies()) {
            throw new IllegalArgumentException("Cannot remove more copies than available");
        }

        //temporary delay for concurrency testing
        /*
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException("Transaction interrupted" , e);
        }

         */

        book.setAvailableCopies(book.getAvailableCopies() - quantity);

        return inventoryMapper.toResponse(book);
    }

    @Override
    @Transactional
    public InventoryResponse returnCopies(Long id, InventoryRequest request) {

        Book book = bookRepository.findByIdForUpdate(id).orElseThrow(
                () -> new RuntimeException("Book not found with id: " + id));

        int quantity = request.quantity();

        int borrowedCopies = book.getTotalCopies() - book.getAvailableCopies();

        if (quantity > borrowedCopies) {
            throw new IllegalArgumentException("Cannot return more copies than available");
        }

        book.setAvailableCopies(book.getAvailableCopies() + quantity);
        return inventoryMapper.toResponse(book);
    }
}
