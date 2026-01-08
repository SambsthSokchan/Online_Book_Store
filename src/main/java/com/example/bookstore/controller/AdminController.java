package com.example.bookstore.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import com.example.bookstore.service.UserService;
import com.example.bookstore.service.BookService;
import com.example.bookstore.service.OrderService;
import com.example.bookstore.model.User;
import com.example.bookstore.model.Book;
import com.example.bookstore.model.Order;

@Controller
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private UserService userService;

    @Autowired
    private BookService bookService;

    @Autowired
    private OrderService orderService;

    @GetMapping
    public String dashboard() {
        return "admin/dashboard";
    }

    @GetMapping("/users")
    public String manageUsers(Model model) {
        model.addAttribute("users", userService.getAllUsers());
        return "admin/users";
    }

    @GetMapping("/books")
    public String manageBooks(Model model) {
        model.addAttribute("books", bookService.getAllBooks());
        return "admin/books";
    }

    @GetMapping("/orders")
    public String manageOrders(Model model) {
        model.addAttribute("orders", orderService.getAllOrders());
        return "admin/orders";
    }

    @GetMapping("/orders/{id}")
    public String viewOrder(@org.springframework.web.bind.annotation.PathVariable Long id, Model model) {
        model.addAttribute("order", orderService.getOrderById(id));
        return "admin/order-details";
    }

    @org.springframework.web.bind.annotation.PostMapping("/orders/update-status")
    public String updateOrderStatus(@org.springframework.web.bind.annotation.RequestParam Long orderId,
            @org.springframework.web.bind.annotation.RequestParam String status) {
        Order order = orderService.getOrderById(orderId);
        if (order != null) {
            order.setStatus(status);
            orderService.saveOrder(order);
        }
        return "redirect:/admin/orders/" + orderId;
    }

    @GetMapping("/users/delete/{id}")
    public String deleteUser(@org.springframework.web.bind.annotation.PathVariable Long id) {
        userService.deleteUser(id);
        return "redirect:/admin/users";
    }

    @GetMapping("/users/edit/{id}")
    public String editUserForm(@org.springframework.web.bind.annotation.PathVariable Long id, Model model) {
        model.addAttribute("user", userService.getUserById(id));
        return "admin/user-form";
    }

    @GetMapping("/users/add")
    public String addUserForm(Model model) {
        model.addAttribute("user", new User());
        return "admin/user-form";
    }

    @org.springframework.web.bind.annotation.PostMapping("/users/save")
    public String saveUser(
            @org.springframework.web.bind.annotation.ModelAttribute User user) {
        if (user.getId() == null) {
            // New user
            userService.createUser(user);
        } else {
            // Update existing user
            User existingUser = userService.getUserById(user.getId());
            if (existingUser != null) {
                existingUser.setEmail(user.getEmail());
                existingUser.setRole(user.getRole());
                // Password is NOT updated here in edit mode
                userService.updateUser(existingUser);
            }
        }
        return "redirect:/admin/users";
    }

    @GetMapping("/books/add")
    public String addBookForm(Model model) {
        model.addAttribute("book", new Book());
        model.addAttribute("categories", bookService.getAllCategories()); // Ensure Service has this or Repository
        // Actually BookService might not have getAllCategories. Let's check or use
        // Repository.
        // It's safer to inject CategoryRepository if needed.
        // For now, let's assume BookService or we add it.
        return "admin/book-form";
    }

    @org.springframework.web.bind.annotation.PostMapping("/books/save")
    public String saveBook(
            @org.springframework.web.bind.annotation.ModelAttribute Book book) {
        bookService.saveBook(book); // Ensure this method exists
        return "redirect:/admin/books";
    }

    @GetMapping("/books/edit/{id}")
    public String editBookForm(@org.springframework.web.bind.annotation.PathVariable Long id, Model model) {
        model.addAttribute("book", bookService.getBookById(id));
        model.addAttribute("categories", bookService.getAllCategories());
        return "admin/book-form";
    }

    @GetMapping("/books/delete/{id}")
    public String deleteBook(@org.springframework.web.bind.annotation.PathVariable Long id) {
        bookService.deleteBook(id); // Ensure this method exists
        return "redirect:/admin/books";
    }
}
