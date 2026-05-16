package com.kumar.libase.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.kumar.libase.entities.Member;

public interface MemberRepository extends JpaRepository<Member, Long> {
    Optional<Member> findByEmail(String email);
}
