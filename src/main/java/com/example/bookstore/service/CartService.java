package com.example.bookstore.service;

import com.example.bookstore.model.Book;
import com.example.bookstore.model.CartItem;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CartService {

    private static final String CART_SESSION_KEY = "cart";

    public void addItem(Book book, int quantity, jakarta.servlet.http.HttpSession session) {
        List<CartItem> cart = getCart(session);
        // Check if item already exists
        for (CartItem item : cart) {
            if (item.getBook().getId().equals(book.getId())) {
                item.setQuantity(item.getQuantity() + quantity);
                return;
            }
        }
        // Add new item
        cart.add(new CartItem(book, quantity));
    }

    public void removeItem(Long bookId, jakarta.servlet.http.HttpSession session) {
        List<CartItem> cart = getCart(session);
        cart.removeIf(item -> item.getBook().getId().equals(bookId));
    }

    @SuppressWarnings("unchecked")
    public List<CartItem> getCart(jakarta.servlet.http.HttpSession session) {
        List<CartItem> cart = (List<CartItem>) session.getAttribute(CART_SESSION_KEY);
        if (cart == null) {
            cart = new ArrayList<>();
            session.setAttribute(CART_SESSION_KEY, cart);
        }
        return cart;
    }

    public double calculateTotal(jakarta.servlet.http.HttpSession session) {
        List<CartItem> cart = getCart(session);
        return cart.stream().mapToDouble(CartItem::getTotalPrice).sum();
    }

    public int getCartCount(jakarta.servlet.http.HttpSession session) {
        List<CartItem> cart = getCart(session);
        return cart.size();
    }

    public void updateQuantity(Long bookId, int quantity, jakarta.servlet.http.HttpSession session) {
        List<CartItem> cart = getCart(session);
        for (CartItem item : cart) {
            if (item.getBook().getId().equals(bookId)) {
                if (quantity > 0) {
                    item.setQuantity(quantity);
                }
                return;
            }
        }
    }
}
