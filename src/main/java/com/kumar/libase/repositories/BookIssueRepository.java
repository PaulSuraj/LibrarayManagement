package com.kumar.libase.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.kumar.libase.entities.BookIssue;

public interface BookIssueRepository extends JpaRepository<BookIssue, Long> {
    long countByStatus(String status);

    List<BookIssue> findByStatusOrderByIssueDateDesc(String status);

    List<BookIssue> findAllByOrderByIssueDateDesc();

    List<BookIssue> findByMemberIdOrderByIssueDateDesc(Long memberId);

    long countByMemberIdAndStatus(Long memberId, String status);
}
