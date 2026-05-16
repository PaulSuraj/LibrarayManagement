package com.kumar.libase.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.kumar.libase.entities.Book;

public interface BookRepository extends JpaRepository<Book, Long> {
    boolean existsByIsbn(String isbn);
}
