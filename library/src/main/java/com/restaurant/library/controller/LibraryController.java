package com.restaurant.library.controller;

import com.restaurant.library.entity.Author;
import com.restaurant.library.entity.Book;
import com.restaurant.library.service.AuthorService;
import com.restaurant.library.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class LibraryController {

    @Autowired
    private BookService bookService;

    @Autowired
    private AuthorService authorService;

    // 1. Show the main page with ALL books (READ Operation with Inner Join)
    @GetMapping("/")
    public String viewHomePage(Model model) {
        // Here we use the custom INNER JOIN query your teacher asked for!
        model.addAttribute("listBooks", bookService.getBooksWithAuthors());
        return "index"; // This tells the Waiter to show 'index.jsp'
    }

    // 2. Show the form to add a new book (CREATE Operation)
    @GetMapping("/showNewBookForm")
    public String showNewBookForm(Model model) {
        Book book = new Book();
        // We create an empty Author so the form doesn't crash
        book.setAuthor(new Author()); 
        model.addAttribute("book", book);
        return "new_book"; // Shows 'new_book.jsp'
    }

    // 3. Save the new book to the database (Handles the form submission)
    @PostMapping("/saveBook")
    public String saveBook(@ModelAttribute("book") Book book) {
        try {
            // First we save the Author
            authorService.saveAuthor(book.getAuthor());
            // Then we save the Book
            bookService.saveBook(book);
        } catch (Exception e) {
            // Teacher requirement: "Handle exceptions in case of any integrity violations"
            System.out.println("Error saving data: " + e.getMessage());
        }
        return "redirect:/"; // Go back to the main page
    }

    // 4. Show the form to edit an old book (UPDATE Operation)
    @GetMapping("/showFormForUpdate/{id}")
    public String showFormForUpdate(@PathVariable(value = "id") Long id, Model model) {
        // Find the book by its ID
        Book book = bookService.getBookById(id);
        model.addAttribute("book", book);
        return "update_book"; // Shows 'update_book.jsp'
    }
}