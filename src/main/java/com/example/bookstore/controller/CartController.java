package com.example.bookstore.controller;

import com.example.bookstore.model.Book;
import com.example.bookstore.service.BookService;
import com.example.bookstore.service.CartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.http.ResponseEntity;
import java.util.HashMap;
import java.util.Map;

@Controller
@RequestMapping("/cart")
public class CartController {

    @Autowired
    private CartService cartService;

    @Autowired
    private BookService bookService;

    @GetMapping
    public String viewCart(jakarta.servlet.http.HttpSession session, Model model) {
        model.addAttribute("cartItems", cartService.getCart(session));
        model.addAttribute("total", cartService.calculateTotal(session));
        return "cart";
    }

    @PostMapping("/add")
    public String addToCart(@RequestParam Long bookId, @RequestParam(defaultValue = "1") int quantity,
            jakarta.servlet.http.HttpSession session) {
        Book book = bookService.getBookById(bookId);
        if (book != null) {
            cartService.addItem(book, quantity, session);
        }
        return "redirect:/cart";
    }

    @PostMapping("/api/add")
    @ResponseBody
    public ResponseEntity<Map<String, Object>> addToCartApi(@RequestParam Long bookId,
            @RequestParam(defaultValue = "1") int quantity,
            jakarta.servlet.http.HttpSession session) {
        Book book = bookService.getBookById(bookId);
        Map<String, Object> response = new HashMap<>();
        if (book != null) {
            cartService.addItem(book, quantity, session);
            response.put("success", true);
            // Calculate new total items count
            int itemCount = cartService.getCart(session).stream().mapToInt(item -> item.getQuantity()).sum();
            response.put("cartCount", itemCount);
        } else {
            response.put("success", false);
        }
        return ResponseEntity.ok(response);
    }

    @PostMapping("/remove")
    public String removeFromCart(@RequestParam Long bookId, jakarta.servlet.http.HttpSession session) {
        cartService.removeItem(bookId, session);
        return "redirect:/cart";
    }

    @PostMapping("/update")
    public String updateCart(@RequestParam Long bookId, @RequestParam String action,
            jakarta.servlet.http.HttpSession session) {
        var cart = cartService.getCart(session);
        for (var item : cart) {
            if (item.getBook().getId().equals(bookId)) {
                if ("increase".equals(action)) {
                    cartService.updateQuantity(bookId, item.getQuantity() + 1, session);
                } else if ("decrease".equals(action)) {
                    if (item.getQuantity() > 1) {
                        cartService.updateQuantity(bookId, item.getQuantity() - 1, session);
                    }
                }
                break;
            }
        }
        return "redirect:/cart";
    }
}
