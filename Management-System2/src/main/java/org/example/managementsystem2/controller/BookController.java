package org.example.managementsystem2.controller;

import lombok.RequiredArgsConstructor;
import org.example.managementsystem2.model.Book;
import org.example.managementsystem2.model.Category;
import org.example.managementsystem2.repository.BookRepository;
import org.example.managementsystem2.repository.CategoriesRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
@RequiredArgsConstructor
public class BookController {

    private final BookRepository bookRepository;
    private final CategoriesRepository categoriesRepository;


    @GetMapping("/books")
    public String books(@RequestParam(required = false) String search,
                        @RequestParam(required = false) Integer categoryId,
                        ModelMap modelMap) {
        List<Book> result;
        if (search != null && !search.isEmpty()) {
            result = bookRepository.searchByTitleOrAuthor(search,search);
            bookRepository.findByCategory_Id(categoryId);
        } else if (categoryId != null) {
            result = bookRepository.findByCategory_Id(categoryId);
        } else {
            result = bookRepository.findAll();
        }

        modelMap.addAttribute("books", result);
        modelMap.addAttribute("categories", categoriesRepository.findAll());
        return "books";
    }

    @GetMapping("/books/add")
    public String addBookForm(ModelMap modelMap) {
        modelMap.addAttribute("book", new Book());
        List<Category> categories = categoriesRepository.findAll();
        modelMap.addAttribute("category", categories);
        return "/addBooks";
    }

    @PostMapping("/books/add")
    public String saveBook(@ModelAttribute Book book) {
        bookRepository.save(book);
        return "redirect:/books";
    }

    @GetMapping("/delete")
    public String deleteBook(@RequestParam Integer id) {
        bookRepository.deleteById(id);
        return "redirect:/books";
    }
}
