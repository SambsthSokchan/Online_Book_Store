package com.example.bookstore;

import com.example.bookstore.model.Book;
import com.example.bookstore.model.Category;
import com.example.bookstore.repository.BookRepository;
import com.example.bookstore.repository.CategoryRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class DataSeeder {

        @Bean
        CommandLineRunner initDatabase(BookRepository bookRepository, CategoryRepository categoryRepository,
                        com.example.bookstore.repository.UserRepository userRepository,
                        org.springframework.security.crypto.password.PasswordEncoder passwordEncoder) {
                return args -> {
                        // Clear existing books to update inventory
                        bookRepository.deleteAll();
                        categoryRepository.deleteAll();
                        userRepository.deleteAll();

                        // Seed Users
                        com.example.bookstore.model.User admin = new com.example.bookstore.model.User();
                        admin.setUsername("admin");
                        admin.setEmail("admin@example.com");
                        admin.setPassword(passwordEncoder.encode("admin123"));
                        admin.setRole("ADMIN");
                        userRepository.save(admin);

                        com.example.bookstore.model.User user = new com.example.bookstore.model.User();
                        user.setUsername("user");
                        user.setEmail("user@example.com");
                        user.setPassword(passwordEncoder.encode("user123"));
                        user.setRole("USER");
                        userRepository.save(user);

                        // Categories
                        // Categories - Helper to find or create
                        Category cFiction = categoryRepository.findByName("Fiction")
                                        .orElseGet(() -> categoryRepository.save(new Category("Fiction")));
                        Category cThriller = categoryRepository.findByName("Thriller")
                                        .orElseGet(() -> categoryRepository.save(new Category("Thriller")));
                        Category cBiography = categoryRepository.findByName("Biography")
                                        .orElseGet(() -> categoryRepository.save(new Category("Biography")));
                        Category cMemoir = categoryRepository.findByName("Memoir")
                                        .orElseGet(() -> categoryRepository.save(new Category("Memoir")));
                        Category cHistory = categoryRepository.findByName("History")
                                        .orElseGet(() -> categoryRepository.save(new Category("History")));

                        // Book 1
                        Book b1 = new Book();
                        b1.setTitle("Please Pay Attention");
                        b1.setAuthor("Jamie Sumner");
                        b1.setDescription("A poignant story about resilience and finding one's voice.");
                        b1.setPrice(12.99);
                        b1.setListPrice(15.99);
                        b1.setImageUrl("/images/please_pay_attention.png");
                        b1.setRating(4.7);
                        b1.setReviewCount(120);
                        b1.setBestSeller(false);
                        b1.setFormat("Paperback");
                        b1.setCategory(cFiction);

                        // Book 2
                        Book b2 = new Book();
                        b2.setTitle("The Corruption of Hollis Brown");
                        b2.setAuthor("K. Ancrum");
                        b2.setDescription("A gripping thriller about survival and moral ambiguity.");
                        b2.setPrice(14.50);
                        b2.setListPrice(18.00);
                        b2.setImageUrl("/images/corruption_hollis_brown.jpg");
                        b2.setRating(4.5);
                        b2.setReviewCount(85);
                        b2.setBestSeller(true);
                        b2.setFormat("Hardcover");
                        b2.setCategory(cThriller);

                        // Book 3
                        Book b3 = new Book();
                        b3.setTitle("Old School Indian");
                        b3.setAuthor("Aaron John Curtis");
                        b3.setDescription("A deep dive into heritage, tradition, and modern identity.");
                        b3.setPrice(18.00);
                        b3.setListPrice(22.50);
                        b3.setImageUrl("/images/old_school_indian.jpg");
                        b3.setRating(4.8);
                        b3.setReviewCount(210);
                        b3.setBestSeller(false);
                        b3.setFormat("Paperback");
                        b3.setCategory(cMemoir);

                        // Book 4
                        Book b4 = new Book();
                        b4.setTitle("Ginseng Roots");
                        b4.setAuthor("Craig Thompson");
                        b4.setDescription("An illustrative memoir exploring personal history and agriculture.");
                        b4.setPrice(22.95);
                        b4.setListPrice(29.99);
                        b4.setImageUrl("/images/ginseng_roots.jpg");
                        b4.setRating(4.9);
                        b4.setReviewCount(340);
                        b4.setBestSeller(true);
                        b4.setFormat("Hardcover");
                        b4.setCategory(cMemoir);

                        // Book 5
                        Book b5 = new Book();
                        b5.setTitle("Serial Killer Games");
                        b5.setAuthor("Kate Posey");
                        b5.setDescription("Temp. Marry. Kill. A dark comedy novel.");
                        b5.setPrice(11.99);
                        b5.setListPrice(14.99);
                        b5.setImageUrl("/images/serial_killer_games.png");
                        b5.setRating(4.6);
                        b5.setReviewCount(95);
                        b5.setBestSeller(false);
                        b5.setFormat("Paperback");
                        b5.setCategory(cThriller);

                        // Book 6
                        Book b6 = new Book();
                        b6.setTitle("Mark Twain");
                        b6.setAuthor("Ron Chernow");
                        b6.setDescription("The definitive biography of America's greatest storyteller.");
                        b6.setPrice(25.00);
                        b6.setListPrice(35.00);
                        b6.setImageUrl("/images/mark_twain_biography.png");
                        b6.setRating(4.9);
                        b6.setReviewCount(1500);
                        b6.setBestSeller(true);
                        b6.setFormat("Hardcover");
                        b6.setCategory(cBiography);

                        // Book 7
                        Book b7 = new Book();
                        b7.setTitle("The Last Horizon");
                        b7.setAuthor("J.D. Salinger");
                        b7.setDescription("A minimalist story about finding the edge of the world.");
                        b7.setPrice(19.99);
                        b7.setListPrice(24.99);
                        b7.setImageUrl("/images/last_horizon.png");
                        b7.setRating(4.2);
                        b7.setReviewCount(400);
                        b7.setBestSeller(false);
                        b7.setFormat("Paperback");
                        b7.setCategory(cFiction);

                        // Book 8
                        Book b8 = new Book();
                        b8.setTitle("Sapiens: A Brief History of Humankind");
                        b8.setAuthor("Yuval Noah Harari");
                        b8.setDescription("A groundbreaking narrative of humanity's creation and evolution.");
                        b8.setPrice(18.99);
                        b8.setListPrice(24.99);
                        b8.setImageUrl("/images/sapiens.png");
                        b8.setRating(4.8);
                        b8.setReviewCount(5000);
                        b8.setBestSeller(true);
                        b8.setFormat("Paperback");
                        b8.setCategory(cHistory);

                        // Book 9
                        Book b9 = new Book();
                        b9.setTitle("Educated");
                        b9.setAuthor("Tara Westover");
                        b9.setDescription(
                                        "A memoir about coming of age in a strict and abusive household in the mountains of Idaho.");
                        b9.setPrice(16.00);
                        b9.setListPrice(28.00);
                        b9.setImageUrl("/images/educated.png");
                        b9.setRating(4.7);
                        b9.setReviewCount(3200);
                        b9.setBestSeller(true);
                        b9.setFormat("Hardcover");
                        b9.setCategory(cMemoir);

                        // Book 10
                        Book b10 = new Book();
                        b10.setTitle("The Silent Patient");
                        b10.setAuthor("Alex Michaelides");
                        b10.setDescription(
                                        "A shocking psychological thriller of a woman's act of violence against her husband.");
                        b10.setPrice(13.50);
                        b10.setListPrice(26.99);
                        b10.setImageUrl("/images/silent_patient.png");
                        b10.setRating(4.5);
                        b10.setReviewCount(1500);
                        b10.setBestSeller(false);
                        b10.setFormat("Paperback");
                        b10.setCategory(cThriller);

                        // Book 11
                        Book b11 = new Book();
                        b11.setTitle("Becoming");
                        b11.setAuthor("Michelle Obama");
                        b11.setDescription("The intimate, powerful, and inspiring memoir by the former First Lady.");
                        b11.setPrice(19.50);
                        b11.setListPrice(32.50);
                        b11.setImageUrl("/images/becoming.jpg");
                        b11.setRating(4.9);
                        b11.setReviewCount(8000);
                        b11.setBestSeller(true);
                        b11.setFormat("Hardcover");
                        b11.setCategory(cBiography);

                        // Book 12
                        Book b12 = new Book();
                        b12.setTitle("1984");
                        b12.setAuthor("George Orwell");
                        b12.setDescription("A dystopian social science fiction novel and cautionary tale.");
                        b12.setPrice(9.99);
                        b12.setListPrice(14.99);
                        b12.setImageUrl("/images/1984.png");
                        b12.setRating(4.6);
                        b12.setReviewCount(10000);
                        b12.setBestSeller(false);
                        b12.setFormat("Mass Market Paperback");
                        b12.setCategory(cFiction);

                        // Book 13
                        Book b13 = new Book();
                        b13.setTitle("The Guns of August");
                        b13.setAuthor("Barbara W. Tuchman");
                        b13.setDescription(
                                        "A military history regarding the events of the first month of World War I.");
                        b13.setPrice(22.00);
                        b13.setListPrice(30.00);
                        b13.setImageUrl("/images/guns_of_august.png");
                        b13.setRating(4.4);
                        b13.setReviewCount(500);
                        b13.setBestSeller(false);
                        b13.setFormat("Hardcover");
                        b13.setCategory(cHistory);

                        // Book 14
                        Book b14 = new Book();
                        b14.setTitle("Steve Jobs");
                        b14.setAuthor("Walter Isaacson");
                        b14.setDescription("The exclusive biography of Steve Jobs.");
                        b14.setPrice(21.00);
                        b14.setListPrice(35.00);
                        b14.setImageUrl("/images/steve_jobs.png");
                        b14.setRating(4.8);
                        b14.setReviewCount(4500);
                        b14.setBestSeller(true);
                        b14.setFormat("Hardcover");
                        b14.setCategory(cBiography);

                        // Book 15
                        Book b15 = new Book();
                        b15.setTitle("Gone Girl");
                        b15.setAuthor("Gillian Flynn");
                        b15.setDescription(
                                        "A thriller novel about a woman who disappears on her fifth wedding anniversary.");
                        b15.setPrice(10.50);
                        b15.setListPrice(25.00);
                        b15.setImageUrl("/images/gone_girl.png");
                        b15.setRating(4.3);
                        b15.setReviewCount(6000);
                        b15.setBestSeller(false);
                        b15.setFormat("Paperback");
                        b15.setCategory(cThriller);

                        // Randomize dates to test filters
                        java.time.LocalDateTime now = java.time.LocalDateTime.now();
                        b1.setCreatedAt(now.minusDays(0)); // Today
                        b2.setCreatedAt(now.minusDays(1)); // Yesterday (This week)
                        b3.setCreatedAt(now.minusDays(3)); // This week
                        b4.setCreatedAt(now.minusDays(5)); // This week
                        b5.setCreatedAt(now.minusDays(8)); // Last week (This month)
                        b6.setCreatedAt(now.minusDays(12)); // This month
                        b7.setCreatedAt(now.minusDays(20)); // This month
                        b8.setCreatedAt(now.minusDays(25)); // This month
                        b9.setCreatedAt(now.minusDays(35)); // Last month
                        b10.setCreatedAt(now.minusDays(40)); // Last month
                        // Others default to now (PrePersist) or set explicitly if needed
                        b11.setCreatedAt(now.minusDays(2)); // This week
                        b12.setCreatedAt(now.minusDays(15)); // This month
                        b13.setCreatedAt(now.minusDays(60)); // Older
                        b14.setCreatedAt(now.minusDays(1)); // Today/Yesterday
                        b15.setCreatedAt(now.minusDays(10)); // This month

                        java.util.Random rand = new java.util.Random();
                        Book[] books = { b1, b2, b3, b4, b5, b6, b7, b8, b9, b10, b11, b12, b13, b14, b15 };
                        for (Book b : books) {
                                b.setStock(rand.nextInt(50)); // Random stock 0-49
                        }

                        // Ensure at least one is out of stock and one is low stock for demo
                        b1.setStock(50); // In Stock
                        b2.setStock(5); // Low Stock
                        b3.setStock(0); // Out of Stock

                        bookRepository.saveAll(List.of(books));
                };
        }
}
