package com.example.bookstore.controller;

import com.example.bookstore.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @Autowired
    private BookService bookService;

    @Autowired
    private com.example.bookstore.service.WishlistService wishlistService;

    @GetMapping("/")
    public String home(Model model, jakarta.servlet.http.HttpSession session) {
        // For now, just show all books as featured. In real app, filter by "Best
        // Seller" or similar.
        model.addAttribute("featuredBooks", bookService.getAllBooks());
        model.addAttribute("wishlistIds", wishlistService.getWishlistBookIds(session));
        return "index";
    }
}
