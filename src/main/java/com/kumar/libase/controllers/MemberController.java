package com.kumar.libase.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.kumar.libase.entities.Member;
import com.kumar.libase.services.MemberService;

import jakarta.validation.Valid;

@Controller
@RequestMapping("/members")
public class MemberController {

    @Autowired
    private MemberService memberService;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("members", memberService.findAll());
        return "members/list";
    }

    @GetMapping("/add")
    public String addForm(Model model) {
        model.addAttribute("member", new Member());
        model.addAttribute("pageTitle", "Add Member");
        return "members/form";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model, RedirectAttributes redirect) {
        return memberService.findById(id)
                .map(member -> {
                    model.addAttribute("member", member);
                    model.addAttribute("pageTitle", "Edit Member");
                    return "members/form";
                })
                .orElseGet(() -> {
                    redirect.addFlashAttribute("errorMessage", "Member not found");
                    return "redirect:/members";
                });
    }

    @PostMapping("/save")
    public String save(@ModelAttribute @Valid Member member, BindingResult result, Model model,
            RedirectAttributes redirect) {
        if (result.hasErrors()) {
            model.addAttribute("pageTitle", member.getId() == null ? "Add Member" : "Edit Member");
            return "members/form";
        }
        try {
            memberService.save(member);
            redirect.addFlashAttribute("successMessage",
                    member.getId() == null ? "Member added successfully" : "Member updated successfully");
            return "redirect:/members";
        } catch (Exception e) {
            model.addAttribute("errorMessage", e.getMessage());
            model.addAttribute("pageTitle", member.getId() == null ? "Add Member" : "Edit Member");
            return "members/form";
        }
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id, RedirectAttributes redirect) {
        try {
            memberService.delete(id);
            redirect.addFlashAttribute("successMessage", "Member deleted successfully");
        } catch (Exception e) {
            redirect.addFlashAttribute("errorMessage", e.getMessage());
        }
        return "redirect:/members";
    }
}
