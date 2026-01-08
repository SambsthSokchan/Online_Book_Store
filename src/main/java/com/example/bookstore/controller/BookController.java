package com.example.bookstore.controller;

import com.example.bookstore.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/books")
public class BookController {

    @Autowired
    private BookService bookService;

    @Autowired
    private com.example.bookstore.repository.CategoryRepository categoryRepository;

    @Autowired
    private com.example.bookstore.service.WishlistService wishlistService;

    @GetMapping
    public String listBooks(
            @org.springframework.web.bind.annotation.RequestParam(required = false) java.util.List<Long> categoryIds,
            @org.springframework.web.bind.annotation.RequestParam(required = false) Double minPrice,
            @org.springframework.web.bind.annotation.RequestParam(required = false) Double maxPrice,
            @org.springframework.web.bind.annotation.RequestParam(required = false, name = "q") String query,
            @org.springframework.web.bind.annotation.RequestParam(required = false) String timeRange,
            @org.springframework.web.bind.annotation.RequestParam(required = false) String sort,
            Model model, jakarta.servlet.http.HttpSession session) {

        // Use filter method if any filter is present, otherwise get all
        java.util.List<com.example.bookstore.model.Book> books;
        if (categoryIds != null || minPrice != null || maxPrice != null || query != null || timeRange != null) {
            books = bookService.filterBooks(categoryIds, minPrice, maxPrice, query, timeRange);
        } else {
            books = bookService.getAllBooks();
        }

        // Apply Sorting
        if (sort != null && !sort.isEmpty()) {
            books = bookService.sortBooks(books, sort);
        }

        model.addAttribute("books", books);
        model.addAttribute("categories", categoryRepository.findAll()); // For sidebar
        // Pass filter values back to view to maintain state
        model.addAttribute("selectedCategoryIds", categoryIds);
        model.addAttribute("minPrice", minPrice);
        model.addAttribute("maxPrice", maxPrice);
        model.addAttribute("query", query);
        model.addAttribute("query", query);
        model.addAttribute("timeRange", timeRange);
        model.addAttribute("sort", sort);

        model.addAttribute("wishlistIds", wishlistService.getWishlistBookIds(session));
        return "books";
    }

    @GetMapping("/bestsellers")
    public String bestSellers(Model model, jakarta.servlet.http.HttpSession session) {
        model.addAttribute("books", bookService.getBestSellers());
        model.addAttribute("pageTitle", "Best Sellers");
        model.addAttribute("wishlistIds", wishlistService.getWishlistBookIds(session));
        return "books";
    }

    @GetMapping("/new-arrivals")
    public String newArrivals(Model model, jakarta.servlet.http.HttpSession session) {
        model.addAttribute("books", bookService.getNewArrivals());
        model.addAttribute("pageTitle", "New Arrivals");
        model.addAttribute("wishlistIds", wishlistService.getWishlistBookIds(session));
        return "books";
    }

    @GetMapping("/search")
    public String searchBooks(@org.springframework.web.bind.annotation.RequestParam("q") String query, Model model,
            jakarta.servlet.http.HttpSession session) {
        model.addAttribute("books", bookService.searchBooks(query));
        model.addAttribute("pageTitle", "Search Results for '" + query + "'");
        model.addAttribute("wishlistIds", wishlistService.getWishlistBookIds(session));
        return "books";
    }

    @GetMapping("/{id}")
    public String getBookDetails(@org.springframework.web.bind.annotation.PathVariable Long id, Model model,
            jakarta.servlet.http.HttpSession session) {
        com.example.bookstore.model.Book book = bookService.getBookById(id);
        if (book != null) {
            model.addAttribute("book", book);
            model.addAttribute("wishlistIds", wishlistService.getWishlistBookIds(session));
            return "book-details";
        } else {
            return "redirect:/books";
        }
    }
}
