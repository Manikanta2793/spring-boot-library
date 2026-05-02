package com.restaurant.library.repository;

import com.restaurant.library.entity.Author;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AuthorRepository extends JpaRepository<Author, Long> {
    // Spring Boot automatically gives us save(), findAll(), findById(), etc!
}