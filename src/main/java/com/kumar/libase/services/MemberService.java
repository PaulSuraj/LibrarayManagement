package com.kumar.libase.services;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.kumar.libase.entities.Member;
import com.kumar.libase.repositories.MemberRepository;

@Service
public class MemberService {

    @Autowired
    private MemberRepository memberRepository;

    public List<Member> findAll() {
        return memberRepository.findAll();
    }

    public Optional<Member> findById(Long id) {
        return memberRepository.findById(id);
    }

    public Member save(Member member) throws Exception {
        Optional<Member> existingEmail = memberRepository.findByEmail(member.getEmail());
        if (existingEmail.isPresent() && !existingEmail.get().getId().equals(member.getId())) {
            throw new Exception("A member with this email already exists");
        }

        if (member.getId() == null) {
            if (member.getPassword() == null || member.getPassword().isBlank()) {
                throw new Exception("Password is required");
            }
        } else {
            Member existing = memberRepository.findById(member.getId())
                    .orElseThrow(() -> new Exception("Member not found"));
            if (member.getPassword() == null || member.getPassword().isBlank()) {
                member.setPassword(existing.getPassword());
            }
        }

        if (member.getJoinedDate() == null) {
            member.setJoinedDate(LocalDate.now());
        }
        return memberRepository.save(member);
    }

    public Member login(String email, String password) throws Exception {
        Member member = memberRepository.findByEmail(email)
                .orElseThrow(() -> new Exception("Invalid email or password"));

        if (member.getPassword() == null || !member.getPassword().equals(password)) {
            throw new Exception("Invalid email or password");
        }
        return member;
    }

    public Member register(Member member) throws Exception {
        if (memberRepository.findByEmail(member.getEmail()).isPresent()) {
            throw new Exception("An account with this email already exists");
        }
        if (member.getPassword() == null || member.getPassword().isBlank()) {
            throw new Exception("Password is required");
        }
        member.setJoinedDate(LocalDate.now());
        return memberRepository.save(member);
    }

    public void delete(Long id) throws Exception {
        if (!memberRepository.existsById(id)) {
            throw new Exception("Member not found");
        }
        memberRepository.deleteById(id);
    }

    public long count() {
        return memberRepository.count();
    }
}
