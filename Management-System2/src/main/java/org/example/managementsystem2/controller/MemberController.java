package org.example.managementsystem2.controller;

import lombok.RequiredArgsConstructor;
import org.example.managementsystem2.model.Book;
import org.example.managementsystem2.model.Category;
import org.example.managementsystem2.model.Member;
import org.example.managementsystem2.repository.MembersRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;

@Controller
@RequiredArgsConstructor
public class MemberController {

    private final MembersRepository membersRepository;

    @GetMapping("/members")
    public String members(ModelMap modelMap) {
        List<Member> memberList = membersRepository.findAll();
        modelMap.addAttribute("members", memberList);
        return "/members";
    }

    @GetMapping("/members/add")
    public String addMembers(ModelMap modelMap) {
        modelMap.addAttribute("member", new Member());
        return "/addMembers";
    }

    @PostMapping("/members/add")
    public String addMembers(@ModelAttribute Member member) {
        membersRepository.save(member);
        return "redirect:/members";

    }
}
