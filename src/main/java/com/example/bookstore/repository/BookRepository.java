package com.example.bookstore.repository;

import com.example.bookstore.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {
        List<Book> findByBestSellerTrue();

        List<Book> findByCategoryId(Long categoryId);

        List<Book> findTop4ByOrderByIdDesc();

        List<Book> findByTitleContainingIgnoreCaseOrAuthorContainingIgnoreCase(String title, String author);

        @org.springframework.data.jpa.repository.Query("SELECT b FROM Book b WHERE " +
                        "(:categoryIds IS NULL OR b.category.id IN :categoryIds) AND " +
                        "(:minPrice IS NULL OR b.price >= :minPrice) AND " +
                        "(:maxPrice IS NULL OR b.price <= :maxPrice) AND " +
                        "(:query IS NULL OR :query = '' OR (LOWER(b.title) LIKE LOWER(CONCAT('%', :query, '%')) OR LOWER(b.author) LIKE LOWER(CONCAT('%', :query, '%'))))")
        List<Book> findWithFilters(
                        @org.springframework.data.repository.query.Param("categoryIds") java.util.List<Long> categoryIds,
                        @org.springframework.data.repository.query.Param("minPrice") Double minPrice,
                        @org.springframework.data.repository.query.Param("maxPrice") Double maxPrice,
                        @org.springframework.data.repository.query.Param("query") String query);
}
