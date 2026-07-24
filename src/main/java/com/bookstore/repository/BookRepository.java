package com.bookstore.repository;

import com.bookstore.entity.Book;
import com.bookstore.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {

    List<Book> findByFeaturedTrue();

    List<Book> findByCategory(Category category);

    List<Book> findByCategoryId(Long categoryId);

    @Query("SELECT b FROM Book b WHERE LOWER(b.title) LIKE LOWER(CONCAT('%', :query, '%')) OR LOWER(b.author) LIKE LOWER(CONCAT('%', :query, '%')) OR b.isbn LIKE CONCAT('%', :query, '%')")
    List<Book> searchBooks(@Param("query") String query);

    @Query("SELECT b FROM Book b WHERE (:categoryId IS NULL OR b.category.id = :categoryId) AND (:minPrice IS NULL OR b.price >= :minPrice) AND (:maxPrice IS NULL OR b.price <= :maxPrice)")
    List<Book> filterBooks(@Param("categoryId") Long categoryId,
                          @Param("minPrice") BigDecimal minPrice,
                          @Param("maxPrice") BigDecimal maxPrice);

    List<Book> findByStockQuantityLessThanEqual(Integer threshold);
}
