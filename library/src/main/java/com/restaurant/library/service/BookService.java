package com.restaurant.library.service;

import com.restaurant.library.entity.Book;
import com.restaurant.library.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {

    @Autowired
    private BookRepository bookRepository; // The Chef calls the Helper

    // Create
    public void saveBook(Book book) {
        bookRepository.save(book);
    }

    // Read All Books (Normal)
    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    // Read All Books using your custom INNER JOIN query!
    public List<Book> getBooksWithAuthors() {
        return bookRepository.findAllBooksWithAuthors();
    }

    // Find One (Used for updating)
    public Book getBookById(Long id) {
        return bookRepository.findById(id).orElse(null);
    }

    // Update
    public void updateBook(Book book) {
        bookRepository.save(book);
    }
}