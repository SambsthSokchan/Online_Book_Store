package com.example.bookstore.controller;

import com.example.bookstore.model.Book;
import com.example.bookstore.service.BookService;
import com.example.bookstore.service.WishlistService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.http.ResponseEntity;
import java.util.HashMap;
import java.util.Map;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/wishlist")
public class WishlistController {

    @Autowired
    private WishlistService wishlistService;

    @Autowired
    private BookService bookService;

    @PostMapping("/add")
    public String addToWishlist(@RequestParam Long bookId, HttpSession session) {
        Book book = bookService.getBookById(bookId);
        if (book != null) {
            wishlistService.addItem(book, session);
        }
        // Redirect back to the previous page
        return "redirect:/books";
    }

    @org.springframework.web.bind.annotation.GetMapping
    public String getWishlist(jakarta.servlet.http.HttpSession session, org.springframework.ui.Model model) {
        model.addAttribute("wishlistItems", wishlistService.getWishlist(session));
        return "wishlist";
    }

    @PostMapping("/remove")
    public String removeFromWishlist(@RequestParam Long bookId, HttpSession session) {
        wishlistService.removeItem(bookId, session);
        return "redirect:/wishlist";
    }

    @PostMapping("/api/toggle")
    @ResponseBody
    public ResponseEntity<Map<String, Object>> toggleWishlist(@RequestParam Long bookId, HttpSession session) {
        Book book = bookService.getBookById(bookId);
        Map<String, Object> response = new HashMap<>();

        if (book != null) {
            // Check existence
            var wishlist = wishlistService.getWishlist(session);
            boolean exists = wishlist.stream().anyMatch(b -> b.getId().equals(bookId));

            if (exists) {
                wishlistService.removeItem(bookId, session);
                response.put("status", "removed");
            } else {
                wishlistService.addItem(book, session);
                response.put("status", "added");
            }
            response.put("success", true);
            response.put("wishlistCount", wishlistService.getWishlist(session).size());
        } else {
            response.put("success", false);
        }
        return ResponseEntity.ok(response);
    }

}
