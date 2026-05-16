package com.kumar.libase.services;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.kumar.libase.entities.Librarian;
import com.kumar.libase.repositories.LibrarianRepository;

@Service
public class LibrarianService {

    @Autowired
    private LibrarianRepository librarianRepository;

    // Register Librarian
    public Librarian saveLibrarian(Librarian librarian) throws Exception {

        if (librarianRepository.findByEmail(librarian.getEmail()).isPresent()) {
            throw new Exception("Another user with same Email already exists");
        }

        return librarianRepository.save(librarian);
    }

    // Login Librarian
    public Librarian login(String email, String password) throws Exception {

        Optional<Librarian> optionalLibrarian = librarianRepository.findByEmail(email);

        if (optionalLibrarian.isEmpty()) {
            throw new Exception("Invalid email or password");
        }

        Librarian librarian = optionalLibrarian.get();

        // FIXED PASSWORD CHECK
        if (!librarian.getPassword().equals(password)) {
            throw new Exception("Invalid email or password");
        }

        return librarian;
    }
}