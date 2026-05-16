package com.kumar.libase.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.kumar.libase.services.BookIssueService;
import com.kumar.libase.services.BookService;
import com.kumar.libase.services.MemberService;

@Controller
@RequestMapping("/issues")
public class IssueController {

    @Autowired
    private BookIssueService bookIssueService;

    @Autowired
    private BookService bookService;

    @Autowired
    private MemberService memberService;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("issues", bookIssueService.findAll());
        return "issues/list";
    }

    @GetMapping("/issue")
    public String issueForm(Model model) {
        model.addAttribute("books", bookService.findAll());
        model.addAttribute("members", memberService.findAll());
        return "issues/issue-form";
    }

    @PostMapping("/issue")
    public String issueBook(@RequestParam Long bookId, @RequestParam Long memberId,
            RedirectAttributes redirect) {
        try {
            bookIssueService.issueBook(bookId, memberId);
            redirect.addFlashAttribute("successMessage", "Book issued successfully");
            return "redirect:/issues";
        } catch (Exception e) {
            redirect.addFlashAttribute("errorMessage", e.getMessage());
            return "redirect:/issues/issue";
        }
    }

    @GetMapping("/return/{id}")
    public String returnBook(@PathVariable Long id, RedirectAttributes redirect) {
        try {
            bookIssueService.returnBook(id);
            redirect.addFlashAttribute("successMessage", "Book returned successfully");
        } catch (Exception e) {
            redirect.addFlashAttribute("errorMessage", e.getMessage());
        }
        return "redirect:/issues";
    }
}
