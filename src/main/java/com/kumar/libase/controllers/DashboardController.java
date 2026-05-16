package com.kumar.libase.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.kumar.libase.services.BookIssueService;
import com.kumar.libase.services.BookService;
import com.kumar.libase.services.MemberService;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/dashboard")
public class DashboardController {

    @Autowired
    private BookService bookService;

    @Autowired
    private MemberService memberService;

    @Autowired
    private BookIssueService bookIssueService;

    @GetMapping
    public String dashboard(Model model, HttpSession session) {
        model.addAttribute("librarianName", session.getAttribute("librarianName"));
        model.addAttribute("totalBooks", bookService.count());
        model.addAttribute("totalMembers", memberService.count());
        model.addAttribute("activeIssues", bookIssueService.countActive());
        model.addAttribute("availableCopies", bookService.countAvailableCopies());
        model.addAttribute("recentIssues", bookIssueService.findActive());
        return "dashboard";
    }
}
