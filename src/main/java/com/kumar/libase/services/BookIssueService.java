package com.kumar.libase.services;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.kumar.libase.entities.Book;
import com.kumar.libase.entities.BookIssue;
import com.kumar.libase.entities.Member;
import com.kumar.libase.repositories.BookIssueRepository;
import com.kumar.libase.repositories.BookRepository;
import com.kumar.libase.repositories.MemberRepository;

@Service
public class BookIssueService {

    @Autowired
    private BookIssueRepository bookIssueRepository;

    @Autowired
    private BookRepository bookRepository;

    @Autowired
    private MemberRepository memberRepository;

    public List<BookIssue> findAll() {
        return bookIssueRepository.findAllByOrderByIssueDateDesc();
    }

    public List<BookIssue> findActive() {
        return bookIssueRepository.findByStatusOrderByIssueDateDesc("ISSUED");
    }

    public long countActive() {
        return bookIssueRepository.countByStatus("ISSUED");
    }

    public List<BookIssue> findByMemberId(Long memberId) {
        return bookIssueRepository.findByMemberIdOrderByIssueDateDesc(memberId);
    }

    public long countActiveByMember(Long memberId) {
        return bookIssueRepository.countByMemberIdAndStatus(memberId, "ISSUED");
    }

    @Transactional
    public BookIssue issueBook(Long bookId, Long memberId) throws Exception {
        Book book = bookRepository.findById(bookId).orElseThrow(() -> new Exception("Book not found"));
        Member member = memberRepository.findById(memberId).orElseThrow(() -> new Exception("Member not found"));

        if (book.getAvailableCopies() <= 0) {
            throw new Exception("No copies available for: " + book.getTitle());
        }

        book.setAvailableCopies(book.getAvailableCopies() - 1);
        bookRepository.save(book);

        BookIssue issue = new BookIssue();
        issue.setBook(book);
        issue.setMember(member);
        issue.setIssueDate(LocalDate.now());
        issue.setStatus("ISSUED");
        return bookIssueRepository.save(issue);
    }

    @Transactional
    public BookIssue returnBook(Long issueId) throws Exception {
        BookIssue issue = bookIssueRepository.findById(issueId)
                .orElseThrow(() -> new Exception("Issue record not found"));

        if ("RETURNED".equals(issue.getStatus())) {
            throw new Exception("This book was already returned");
        }

        issue.setStatus("RETURNED");
        issue.setReturnDate(LocalDate.now());

        Book book = issue.getBook();
        book.setAvailableCopies(book.getAvailableCopies() + 1);
        bookRepository.save(book);

        return bookIssueRepository.save(issue);
    }
}
