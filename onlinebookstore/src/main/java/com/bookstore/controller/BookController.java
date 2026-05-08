package com.bookstore.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.bookstore.model.Book;

@RestController
@RequestMapping("/books")
public class BookController {

    List<Book> books = new ArrayList<>();

    public BookController() {
        books.add(new Book(1, "Java Programming", "James"));
        books.add(new Book(2, "Spring Boot Guide", "Rod"));
        books.add(new Book(3, "Database Systems", "Navathe"));
    }

    // READ
    @GetMapping
    public List<Book> getBooks() {
        return books;
    }

    // CREATE
    @PostMapping
    public Book addBook(@RequestBody Book book) {
        books.add(book);
        return book;
    }

    // UPDATE
    @PutMapping("/{id}")
    public String updateBook(@PathVariable int id, @RequestBody Book newBook) {
        for (Book book : books) {
            if (book.getId() == id) {
                book.setTitle(newBook.getTitle());
                book.setAuthor(newBook.getAuthor());
                return "Book updated successfully";
            }
        }
        return "Book not found";
    }

    // DELETE
    @DeleteMapping("/{id}")
    public String deleteBook(@PathVariable int id) {
        books.removeIf(book -> book.getId() == id);
        return "Book deleted successfully";
    }
}