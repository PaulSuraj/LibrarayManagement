package com.kumar.libase.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.kumar.libase.config.SessionKeys;
import com.kumar.libase.entities.Librarian;
import com.kumar.libase.services.LibrarianService;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;


@Controller
public class LibrarianController {

    @Autowired
    private LibrarianService librarianService;

    @GetMapping()
    public String showRegistrationForm(Model model) {
        model.addAttribute("librarian", new Librarian());
        return "register";
    }

    @PostMapping("/register")
    public String registerLibrarian(@ModelAttribute @Valid Librarian librarian, BindingResult result, Model model) {
        if (result.hasErrors()) {
             model.addAttribute("errorMessage", "Error fill all fields marked with * "+result);
            return "register";
        }
        try {
            librarianService.saveLibrarian(librarian);
            model.addAttribute("successMessage", "Registration successful");
            return "register";
        } catch (Exception e) {
            model.addAttribute("errorMessage", e.getMessage());
            return "register";
        }
    }

    @GetMapping("/login")
    public String showLoginForm() {
        return "login";
    }

    @PostMapping("/login")
    public String login(@RequestParam String email, @RequestParam String password, Model model,
            HttpSession session) {
        try {
            Librarian librarian = librarianService.login(email, password);
            session.setAttribute(SessionKeys.LIBRARIAN_ID, librarian.getId());
            session.setAttribute(SessionKeys.LIBRARIAN_NAME, librarian.getFullName());
            return "redirect:/dashboard";
        } catch (Exception e) {
            model.addAttribute("errorMessage", e.getMessage());
            return "login";
        }
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }
}

