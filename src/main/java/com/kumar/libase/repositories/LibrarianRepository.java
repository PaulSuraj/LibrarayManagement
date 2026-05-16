package com.kumar.libase.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.kumar.libase.entities.Librarian;

public interface LibrarianRepository extends JpaRepository<Librarian,Long>{
    
    Optional<Librarian> findByEmail(String email);
}
