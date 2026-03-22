package com.klu.skill6.controller;

import org.springframework.web.bind.annotation.*;
import com.klu.skill6.model.Book;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;


@RestController
@RequestMapping("/library")
public class LibraryController {

    // In-memory list
    private List<Book> bookList = new ArrayList<>();

    // 2. Welcome API
    @GetMapping("/welcome")
    public String welcome() {
        return "Welcome to Online Library System!";
    }

    // 3. Count API
    @GetMapping("/count")
    public int getBookCount() {
        return 100;
    }

    // 4. Price API
    @GetMapping("/price")
    public double getPrice() {
        return 499.99;
    }

    // 5. Get all book titles
    @GetMapping("/books")
    public List<String> getBooks() {
        return Arrays.asList("Java Basics", "Spring Boot Guide", "Data Structures");
    }

    // 6. Get book by ID
    @GetMapping("/books/{id}")
    public String getBookById(@PathVariable int id) {
        return "Details of Book with ID: " + id;
    }

    // 7. Search book
    @GetMapping("/search")
    public String searchBook(@RequestParam String title) {
        return "Searching for book with title: " + title;
    }

    // 8. Author API
    @GetMapping("/author/{name}")
    public String getAuthor(@PathVariable String name) {
        return "Books written by: " + name;
    }

    // 9. Add book (POST)
    @PostMapping("/addbook")
    public String addBook(@RequestBody Book book) {
        bookList.add(book);
        return "Book added successfully!";
    }

    // 10. View all books
    @GetMapping("/viewbooks")
    public List<Book> viewBooks() {
        return bookList;
    }
}