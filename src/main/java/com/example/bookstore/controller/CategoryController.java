package com.example.bookstore.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/categories")
public class CategoryController {

    @org.springframework.beans.factory.annotation.Autowired
    private com.example.bookstore.service.CategoryService categoryService;

    @org.springframework.beans.factory.annotation.Autowired
    private com.example.bookstore.repository.BookRepository bookRepository;

    @org.springframework.web.bind.annotation.GetMapping
    public String listCategories(org.springframework.ui.Model model) {
        model.addAttribute("categories", categoryService.getAllCategories());
        return "categories";
    }

    @org.springframework.web.bind.annotation.GetMapping("/{id}")
    public String getCategory(@org.springframework.web.bind.annotation.PathVariable Long id,
            org.springframework.ui.Model model) {
        com.example.bookstore.model.Category category = categoryService.getCategoryById(id);
        if (category != null) {
            model.addAttribute("category", category);
            model.addAttribute("books", bookRepository.findByCategoryId(id));
            model.addAttribute("pageTitle", category.getName());
        }
        return "books";
    }
}
