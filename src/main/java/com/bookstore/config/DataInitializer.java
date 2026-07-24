package com.bookstore.config;

import com.bookstore.entity.*;
import com.bookstore.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.Arrays;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private CategoryRepository categoryRepository;

    @Autowired
    private BookRepository bookRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        if (userRepository.count() == 0) {
            seedUsers();
        }
        if (categoryRepository.count() == 0) {
            seedCategoriesAndBooks();
        }
    }

    private void seedUsers() {
        // Admin User
        User admin = new User(
                "Store Administrator",
                "admin@bookstore.com",
                passwordEncoder.encode("admin123"),
                Role.ROLE_ADMIN,
                "100 Book Street, Tech City, TC 10001",
                "+1 555-019-2831"
        );
        userRepository.save(admin);

        // Standard User
        User user = new User(
                "John Doe",
                "john@example.com",
                passwordEncoder.encode("user123"),
                Role.ROLE_USER,
                "452 Reader Avenue, Apartment 4B, New York, NY 10001",
                "+1 555-014-9922"
        );
        userRepository.save(user);
    }

    private void seedCategoriesAndBooks() {
        // Category 1: Computer Science & Tech
        Category cs = new Category("Computer Science & Tech", "Programming, System Design, AI, and Software Engineering", "computer-science", "bi-code-slash");
        Category fiction = new Category("Fiction & Literature", "Best-selling novels, classic literature, and timeless tales", "fiction", "bi-journal-bookmark-fill");
        Category business = new Category("Business & Leadership", "Startup guides, economics, personal finance, and management", "business", "bi-briefcase-fill");
        Category science = new Category("Science & Cosmos", "Astronomy, physics, biology, and scientific exploration", "science", "bi-rocket-takeoff-fill");
        Category fantasy = new Category("Fantasy & Sci-Fi", "Epic fantasy realms, space adventures, and futuristic sci-fi", "fantasy", "bi-stars");

        categoryRepository.saveAll(Arrays.asList(cs, fiction, business, science, fantasy));

        // Books for CS & Tech
        Book b1 = new Book(
                "Clean Code: A Handbook of Agile Software Craftsmanship",
                "Robert C. Martin",
                "978-0132350884",
                new BigDecimal("44.99"),
                new BigDecimal("36.99"),
                25,
                "Even bad code can function. But if code isn't clean, it can bring a development organization to its knees. Every year, countless hours and significant resources are lost because of poorly written code. But it doesn't have to be that way.",
                cs,
                "https://images.unsplash.com/photo-1532012197267-da84d127e765?auto=format&fit=crop&w=600&q=80",
                4.9,
                464,
                "Prentice Hall",
                2008,
                true
        );

        Book b2 = new Book(
                "Designing Data-Intensive Applications",
                "Martin Kleppmann",
                "978-1449373320",
                new BigDecimal("49.99"),
                new BigDecimal("41.50"),
                18,
                "Data is at the center of many challenges in system design today. Difficult issues such as scalability, consistency, reliability, efficiency, and maintainability need to be figured out. This book helps you navigate the diverse landscape of databases and message brokers.",
                cs,
                "https://images.unsplash.com/photo-1544716278-ca5e3f4abd8c?auto=format&fit=crop&w=600&q=80",
                4.9,
                616,
                "O'Reilly Media",
                2017,
                true
        );

        Book b3 = new Book(
                "Spring Boot in Action",
                "Craig Walls",
                "978-1617292545",
                new BigDecimal("39.99"),
                new BigDecimal("32.99"),
                30,
                "Spring Boot in Action is a clearly written guide to the Spring Boot framework. It operates on the principle that Spring development should be fast, effortless, and accessible to everyone.",
                cs,
                "https://images.unsplash.com/photo-1512820790803-83ca734da794?auto=format&fit=crop&w=600&q=80",
                4.7,
                264,
                "Manning Publications",
                2016,
                false
        );

        // Books for Fiction
        Book b4 = new Book(
                "To Kill a Mockingbird",
                "Harper Lee",
                "978-0061120084",
                new BigDecimal("18.99"),
                new BigDecimal("14.99"),
                40,
                "The unforgettable novel of a childhood in a sleepy Southern town and the crisis of conscience that rocked it. Set in the American South during the Great Depression, it remains a timeless classic.",
                fiction,
                "https://images.unsplash.com/photo-1543002588-bfa74002ed7e?auto=format&fit=crop&w=600&q=80",
                4.8,
                336,
                "Harper Perennial",
                1960,
                true
        );

        Book b5 = new Book(
                "1984 (George Orwell Classic)",
                "George Orwell",
                "978-0451524935",
                new BigDecimal("15.99"),
                new BigDecimal("11.99"),
                35,
                "Winston Smith tackles Big Brother's totalitarian regime in Oceania, where independent thinking is forbidden and truth is dictated by the Ministry of Truth.",
                fiction,
                "https://images.unsplash.com/photo-1497633762265-9d179a990aa6?auto=format&fit=crop&w=600&q=80",
                4.8,
                328,
                "Signet Classic",
                1949,
                false
        );

        // Books for Business
        Book b6 = new Book(
                "The Lean Startup",
                "Eric Ries",
                "978-0307887894",
                new BigDecimal("29.99"),
                new BigDecimal("22.99"),
                22,
                "Most startups fail. But many of those failures are preventable. The Lean Startup is a new approach being adopted across the globe, changing the way companies are built and new products are launched.",
                business,
                "https://images.unsplash.com/photo-1589829085413-56de8ae18c73?auto=format&fit=crop&w=600&q=80",
                4.7,
                336,
                "Crown Business",
                2011,
                true
        );

        Book b7 = new Book(
                "Atomic Habits",
                "James Clear",
                "978-0735211292",
                new BigDecimal("27.00"),
                new BigDecimal("19.99"),
                50,
                "An Easy & Proven Way to Build Good Habits & Break Bad Ones. No matter your goals, Atomic Habits offers a proven framework for improving every day.",
                business,
                "https://images.unsplash.com/photo-1544947950-fa07a98d237f?auto=format&fit=crop&w=600&q=80",
                4.9,
                320,
                "Avery",
                2018,
                true
        );

        // Books for Science
        Book b8 = new Book(
                "Astrophysics for People in a Hurry",
                "Neil deGrasse Tyson",
                "978-0393609394",
                new BigDecimal("18.95"),
                new BigDecimal("13.99"),
                15,
                "What is the nature of space and time? How do we fit within the universe? How does the universe fit within us? There's no better guide through these mind-expanding questions than acclaimed astrophysicist Neil deGrasse Tyson.",
                science,
                "https://images.unsplash.com/photo-1451187580459-43490279c0fa?auto=format&fit=crop&w=600&q=80",
                4.6,
                224,
                "W. W. Norton & Company",
                2017,
                false
        );

        // Books for Fantasy
        Book b9 = new Book(
                "The Hobbit",
                "J.R.R. Tolkien",
                "978-0547928227",
                new BigDecimal("16.99"),
                new BigDecimal("12.50"),
                28,
                "Bilbo Baggins is a hobbit who enjoys a comfortable, unambitious life, seldom traveling further than the pantry of his hobbit-hole in Bag End. But his contentment is disturbed when the wizard Gandalf and a company of thirteen dwarves arrive.",
                fantasy,
                "https://images.unsplash.com/photo-1518770660439-4636190af475?auto=format&fit=crop&w=600&q=80",
                4.9,
                300,
                "Mariner Books",
                1937,
                true
        );

        Book b10 = new Book(
                "Dune (Dune Chronicles #1)",
                "Frank Herbert",
                "978-0441172719",
                new BigDecimal("21.99"),
                new BigDecimal("16.99"),
                3, // Low stock alert demo
                "Set on the desert planet Arrakis, Dune is the story of the boy Paul Atreides, heir to a noble family tasked with ruling an inhospitable world where the only thing of value is the spice melange.",
                fantasy,
                "https://images.unsplash.com/photo-1506880018603-83d5b814b5a6?auto=format&fit=crop&w=600&q=80",
                4.8,
                688,
                "Ace",
                1965,
                true
        );

        bookRepository.saveAll(Arrays.asList(b1, b2, b3, b4, b5, b6, b7, b8, b9, b10));
    }
}
