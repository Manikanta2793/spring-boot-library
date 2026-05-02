package com.restaurant.library.service;

import com.restaurant.library.entity.Author;
import com.restaurant.library.repository.AuthorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AuthorService {

    @Autowired
    private AuthorRepository authorRepository; // The Chef calls the Helper

    // Create
    public void saveAuthor(Author author) {
        authorRepository.save(author);
    }

    // Read All
    public List<Author> getAllAuthors() {
        return authorRepository.findAll();
    }

    // Find One (Used for updating)
    public Author getAuthorById(Long id) {
        return authorRepository.findById(id).orElse(null);
    }

    // Update
    public void updateAuthor(Author author) {
        authorRepository.save(author);
    }
}