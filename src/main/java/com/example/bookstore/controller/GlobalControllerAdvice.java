package com.example.bookstore.controller;

import com.example.bookstore.service.CartService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

@ControllerAdvice
public class GlobalControllerAdvice {

    @Autowired
    private CartService cartService;

    @Autowired
    private com.example.bookstore.service.WishlistService wishlistService;

    @Autowired
    private com.example.bookstore.service.UserService userService;

    @ModelAttribute("cartCount")
    public int populateCartCount(HttpSession session) {
        return cartService.getCartCount(session);
    }

    @ModelAttribute("wishlistCount")
    public int populateWishlistCount(HttpSession session) {
        return wishlistService.getWishlist(session).size();
    }

    @ModelAttribute("currentUser")
    public com.example.bookstore.model.User populateCurrentUser(java.security.Principal principal) {
        if (principal != null) {
            return userService.findByUsername(principal.getName());
        }
        return null;
    }
}
