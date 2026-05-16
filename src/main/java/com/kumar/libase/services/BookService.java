package com.kumar.libase.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.kumar.libase.entities.Book;
import com.kumar.libase.repositories.BookRepository;

@Service
public class BookService {

    @Autowired
    private BookRepository bookRepository;

    public List<Book> findAll() {
        return bookRepository.findAll();
    }

    public Optional<Book> findById(Long id) {
        return bookRepository.findById(id);
    }

    public Book save(Book book) throws Exception {
        if (book.getId() == null && book.getIsbn() != null && !book.getIsbn().isBlank()
                && bookRepository.existsByIsbn(book.getIsbn())) {
            throw new Exception("A book with this ISBN already exists");
        }
        if (book.getId() == null) {
            book.setAvailableCopies(book.getTotalCopies());
        } else {
            Book existing = bookRepository.findById(book.getId())
                    .orElseThrow(() -> new Exception("Book not found"));
            int issued = existing.getTotalCopies() - existing.getAvailableCopies();
            if (book.getTotalCopies() < issued) {
                throw new Exception("Total copies cannot be less than issued copies (" + issued + ")");
            }
            book.setAvailableCopies(book.getTotalCopies() - issued);
        }
        return bookRepository.save(book);
    }

    public void delete(Long id) throws Exception {
        Book book = bookRepository.findById(id).orElseThrow(() -> new Exception("Book not found"));
        if (book.getAvailableCopies() < book.getTotalCopies()) {
            throw new Exception("Cannot delete: some copies are currently issued");
        }
        bookRepository.delete(book);
    }

    public long count() {
        return bookRepository.count();
    }

    public long countAvailableCopies() {
        return bookRepository.findAll().stream()
                .mapToLong(Book::getAvailableCopies)
                .sum();
    }
}
