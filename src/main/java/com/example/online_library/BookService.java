package com.example.online_library;

import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

@Service
public class BookService {

    private final Map<Long, Book> bookMap;
    private Long idCounter;

    public BookService() {
        this.bookMap = new HashMap<>();
        this.idCounter = 0L;
    }

    public List<Book> getAll() {
        return bookMap.values().stream().toList();
    }

    public Book create(Book bookToCreate) {
        Long newId = ++idCounter;
        Book newBook = new Book(
                newId,
                bookToCreate.name(),
                bookToCreate.authorName(),
                bookToCreate.publicationYear(),
                bookToCreate.pageNumber(),
                bookToCreate.cost()
        );

        bookMap.put(newId, newBook);
        return newBook;
    }

    public Book getById(Long id) {
        Book book = bookMap.get(id);

        if (book == null) {
            throw new RuntimeException(
                    "No found books by id: %s".formatted(id)
            );
        }

        return book;
    }

    public void deleteById(Long id) {
        if (bookMap.get(id) == null) {
            throw new RuntimeException(
                    "No found books by id: %s".formatted(id)
            );
        }

        bookMap.remove(id);
    }

    public Book updateBook(Long id, Book bookToUpdate) {
        if (bookMap.get(id) == null) {
            throw new RuntimeException(
                    "No found books by id: %s".formatted(id)
            );
        }

        Book newBook = new Book(
                id,
                bookToUpdate.name(),
                bookToUpdate.authorName(),
                bookToUpdate.publicationYear(),
                bookToUpdate.pageNumber(),
                bookToUpdate.cost()
        );

        bookMap.put(id, newBook);

        return newBook;
    }

    public List<Book> searchBooksByAuthorAndMaxCost(String author, Integer maxCost) {
        return bookMap.values().stream()
                .filter(b -> author == null || Objects.equals(b.authorName(), author))
                .filter(b -> maxCost == null || b.cost() < maxCost)
                .toList();
    }
}
