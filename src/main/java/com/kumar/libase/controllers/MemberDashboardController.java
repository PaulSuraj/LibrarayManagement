package com.kumar.libase.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.kumar.libase.config.SessionKeys;
import com.kumar.libase.services.BookIssueService;
import com.kumar.libase.services.BookService;
import com.kumar.libase.services.MemberService;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/member/dashboard")
public class MemberDashboardController {

    @Autowired
    private MemberService memberService;

    @Autowired
    private BookIssueService bookIssueService;

    @Autowired
    private BookService bookService;

    @GetMapping
    public String dashboard(HttpSession session, Model model) {
        Long memberId = (Long) session.getAttribute(SessionKeys.MEMBER_ID);
        memberService.findById(memberId).ifPresent(member -> {
            model.addAttribute("member", member);
            model.addAttribute("memberName", member.getFullName());
            model.addAttribute("myIssues", bookIssueService.findByMemberId(memberId));
            model.addAttribute("activeBorrowed", bookIssueService.countActiveByMember(memberId));
            model.addAttribute("availableBooks", bookService.findAll());
        });
        return "member/dashboard";
    }
}
