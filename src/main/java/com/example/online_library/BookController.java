package com.example.online_library;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/books")
public class BookController {

    private static final Logger log = LoggerFactory.getLogger(BookController.class);

    private final BookService bookService;

    @Autowired
    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    @GetMapping
    public ResponseEntity<List<Book>> getAllBooks() {
        log.info("Get request for getAllBooks");

        return new ResponseEntity<>(bookService.getAll(), HttpStatus.FOUND);
    }

    @GetMapping("/filter")
    public ResponseEntity<List<Book>> searchBooksByFilter(
            @RequestParam(value = "author", required = false) String author,
            @RequestParam(value = "maxCost", required = false) Integer maxCost
    ) {
        log.info("Get request for searchBooksByFilter");

        return new ResponseEntity<>(bookService.searchBooksByAuthorAndMaxCost(author, maxCost),
                                    HttpStatus.FOUND);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Book> getBookById(@PathVariable("id") Long id) {
        log.info("Get request for getBookById, id = {}", id);

        return new ResponseEntity<>(bookService.getById(id), HttpStatus.FOUND);
    }

    @PostMapping
    public ResponseEntity<Book> createBook(@RequestBody Book book) {
        log.info("Post request for createBook, book = {}", book);

        return new ResponseEntity<>(bookService.create(book), HttpStatus.CREATED);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBook(@PathVariable("id") Long id) {
        log.info("Delete request for deleteBook, id = {}", id);
        bookService.deleteById(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Book> updateBook(
            @PathVariable("id") Long id,
            @RequestBody Book bookToUpdate
    ) {
        log.info("Put request for updateBook, id = {}, book = {}", id, bookToUpdate);

        return new ResponseEntity<>(bookService.updateBook(id, bookToUpdate), HttpStatus.OK);
    }
}

