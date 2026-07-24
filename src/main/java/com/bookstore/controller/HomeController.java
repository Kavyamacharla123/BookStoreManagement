package com.bookstore.controller;

import com.bookstore.entity.Book;
import com.bookstore.entity.Category;
import com.bookstore.service.BookService;
import com.bookstore.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Controller
public class HomeController {

    @Autowired
    private BookService bookService;

    @Autowired
    private CategoryService categoryService;

    @GetMapping("/")
    public String index(Model model) {
        List<Book> featuredBooks = bookService.getFeaturedBooks();
        List<Book> allBooks = bookService.getAllBooks();
        model.addAttribute("featuredBooks", featuredBooks);
        model.addAttribute("recentBooks", allBooks);
        return "index";
    }

    @GetMapping("/catalog")
    public String catalog(
            @RequestParam(name = "categoryId", required = false) Long categoryId,
            @RequestParam(name = "minPrice", required = false) BigDecimal minPrice,
            @RequestParam(name = "maxPrice", required = false) BigDecimal maxPrice,
            Model model) {
        List<Book> books;
        if (categoryId != null || minPrice != null || maxPrice != null) {
            books = bookService.filterBooks(categoryId, minPrice, maxPrice);
        } else {
            books = bookService.getAllBooks();
        }
        model.addAttribute("books", books);
        model.addAttribute("selectedCategoryId", categoryId);
        model.addAttribute("minPrice", minPrice);
        model.addAttribute("maxPrice", maxPrice);
        return "catalog";
    }

    @GetMapping("/search")
    public String search(@RequestParam("query") String query, Model model) {
        List<Book> searchResults = bookService.searchBooks(query);
        model.addAttribute("books", searchResults);
        model.addAttribute("searchQuery", query);
        return "catalog";
    }

    @GetMapping("/category/{slug}")
    public String categoryBySlug(@PathVariable("slug") String slug, Model model) {
        Optional<Category> categoryOpt = categoryService.getCategoryBySlug(slug);
        if (categoryOpt.isPresent()) {
            Category category = categoryOpt.get();
            List<Book> books = bookService.getBooksByCategory(category);
            model.addAttribute("books", books);
            model.addAttribute("selectedCategory", category);
            model.addAttribute("selectedCategoryId", category.getId());
            return "catalog";
        }
        return "redirect:/catalog";
    }

    @GetMapping("/books/{id}")
    public String bookDetails(@PathVariable("id") Long id, Model model) {
        Optional<Book> bookOpt = bookService.getBookById(id);
        if (bookOpt.isPresent()) {
            Book book = bookOpt.get();
            List<Book> relatedBooks = bookService.getBooksByCategory(book.getCategory());
            relatedBooks.removeIf(b -> b.getId().equals(book.getId()));
            model.addAttribute("book", book);
            model.addAttribute("relatedBooks", relatedBooks);
            return "book-detail";
        }
        return "redirect:/catalog";
    }
}
