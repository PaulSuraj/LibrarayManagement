package com.kumar.libase.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.kumar.libase.config.SessionKeys;
import com.kumar.libase.entities.Member;
import com.kumar.libase.services.MemberService;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;

@Controller
@RequestMapping("/member")
public class MemberAuthController {

    @Autowired
    private MemberService memberService;

    @GetMapping("/login")
    public String showLoginForm() {
        return "member/login";
    }

    @PostMapping("/login")
    public String login(@RequestParam String email, @RequestParam String password, Model model,
            HttpSession session) {
        try {
            Member member = memberService.login(email, password);
            session.setAttribute(SessionKeys.MEMBER_ID, member.getId());
            session.setAttribute(SessionKeys.MEMBER_NAME, member.getFullName());
            return "redirect:/member/dashboard";
        } catch (Exception e) {
            model.addAttribute("errorMessage", e.getMessage());
            return "member/login";
        }
    }

    @GetMapping("/register")
    public String showRegisterForm(Model model) {
        model.addAttribute("member", new Member());
        return "member/register";
    }

    @PostMapping("/register")
    public String register(@ModelAttribute @Valid Member member, BindingResult result, Model model) {
        if (result.hasErrors()) {
            return "member/register";
        }
        if (member.getPassword() == null || member.getPassword().isBlank()) {
            model.addAttribute("errorMessage", "Password is required");
            return "member/register";
        }
        try {
            memberService.register(member);
            model.addAttribute("successMessage", "Registration successful. Please login.");
            return "member/login";
        } catch (Exception e) {
            model.addAttribute("errorMessage", e.getMessage());
            return "member/register";
        }
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/member/login";
    }
}
