package org.example.managementsystem2.controller;

import lombok.RequiredArgsConstructor;
import org.example.managementsystem2.model.Book;
import org.example.managementsystem2.model.Category;
import org.example.managementsystem2.repository.CategoriesRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;

@Controller
@RequiredArgsConstructor
public class CategoryController {

    private final CategoriesRepository categoriesRepository;

    @GetMapping("/categories")
    public String category(ModelMap modelMap) {
        List<Category> categoryList = categoriesRepository.findAll();
        modelMap.addAttribute("categories", categoryList);
        return "/categories";
    }

    @GetMapping("/categories/add")
    public String addCategories(ModelMap modelMap){
        modelMap.addAttribute("categories",new Category());
        return "/addCategories";
    }

    @PostMapping("/categories/add")
    public String addCategories(@ModelAttribute Category category) {
        categoriesRepository.save(category);
        return "redirect:/categories";
    }


}
