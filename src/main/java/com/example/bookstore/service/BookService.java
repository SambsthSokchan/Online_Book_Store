package com.example.bookstore.service;

import com.example.bookstore.repository.BookRepository;
import com.example.bookstore.model.Book;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class BookService {

    @Autowired
    private BookRepository bookRepository;

    @Autowired
    private com.example.bookstore.repository.CategoryRepository categoryRepository;

    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    public void saveBook(Book book) {
        bookRepository.save(book);
    }

    public void deleteBook(Long id) {
        bookRepository.deleteById(id);
    }

    public List<com.example.bookstore.model.Category> getAllCategories() {
        return categoryRepository.findAll();
    }

    public List<Book> getBestSellers() {
        return bookRepository.findByBestSellerTrue();
    }

    public Book getBookById(Long id) {
        return bookRepository.findById(id).orElse(null);
    }

    public List<Book> getNewArrivals() {
        return bookRepository.findTop4ByOrderByIdDesc();
    }

    public List<Book> searchBooks(String query) {
        return bookRepository.findByTitleContainingIgnoreCaseOrAuthorContainingIgnoreCase(query, query);
    }

    public List<Book> filterBooks(List<Long> categoryIds, Double minPrice, Double maxPrice, String query,
            String timeRange) {
        List<Book> books = bookRepository.findWithFilters(
                (categoryIds != null && categoryIds.isEmpty()) ? null : categoryIds,
                minPrice,
                maxPrice,
                query);

        if (timeRange == null || timeRange.isEmpty()) {
            return books;
        }

        java.time.LocalDateTime now = java.time.LocalDateTime.now();
        java.time.LocalDateTime startDate;

        switch (timeRange.toLowerCase()) {
            case "today":
                startDate = now.toLocalDate().atStartOfDay();
                break;
            case "week":
                startDate = now.with(java.time.temporal.TemporalAdjusters.previousOrSame(java.time.DayOfWeek.MONDAY))
                        .toLocalDate().atStartOfDay();
                break;
            case "month":
                startDate = now.with(java.time.temporal.TemporalAdjusters.firstDayOfMonth()).toLocalDate()
                        .atStartOfDay();
                break;
            default:
                return books;
        }

        return books.stream()
                .filter(b -> b.getCreatedAt() != null && !b.getCreatedAt().isBefore(startDate))
                .collect(Collectors.toList());
    }

    public List<Book> sortBooks(List<Book> books, String sort) {
        switch (sort) {
            case "newest":
                // Assuming ID is proxy for newness or we check createdAt
                // Simple assumption: Higher ID = Newer
                return books.stream().sorted(Comparator.comparing(Book::getId).reversed()).collect(Collectors.toList());
            case "price_asc":
                return books.stream().sorted(Comparator.comparing(Book::getPrice)).collect(Collectors.toList());
            case "price_desc":
                return books.stream().sorted(Comparator.comparing(Book::getPrice).reversed())
                        .collect(Collectors.toList());
            case "popular":
                return books.stream().sorted(Comparator.comparing(Book::getRating).reversed())
                        .collect(Collectors.toList());
            default:
                return books;
        }
    }
}
