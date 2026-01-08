package com.example.bookstore.service;

import com.example.bookstore.model.Book;
import com.example.bookstore.model.WishlistItem;
import org.springframework.stereotype.Service;

import jakarta.servlet.http.HttpSession;
import java.util.ArrayList;
import java.util.List;

@Service
public class WishlistService {

    private static final String WISHLIST_SESSION_KEY = "wishlist";

    public void addItem(Book book, HttpSession session) {
        List<WishlistItem> wishlist = getWishlist(session);
        // Check duplication
        boolean exists = wishlist.stream().anyMatch(item -> item.getBook().getId().equals(book.getId()));
        if (!exists) {
            wishlist.add(new WishlistItem(book));
        }
    }

    public void removeItem(Long bookId, HttpSession session) {
        List<WishlistItem> wishlist = getWishlist(session);
        wishlist.removeIf(item -> item.getBook().getId().equals(bookId));
    }

    @SuppressWarnings("unchecked")
    public List<WishlistItem> getWishlist(HttpSession session) {
        List<WishlistItem> wishlist = (List<WishlistItem>) session.getAttribute(WISHLIST_SESSION_KEY);
        if (wishlist == null) {
            wishlist = new ArrayList<>();
            session.setAttribute(WISHLIST_SESSION_KEY, wishlist);
        }
        return wishlist;
    }

    public java.util.Set<Long> getWishlistBookIds(HttpSession session) {
        return getWishlist(session).stream()
                .map(item -> item.getBook().getId())
                .collect(java.util.stream.Collectors.toSet());
    }
}
