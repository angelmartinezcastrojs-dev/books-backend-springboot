package com.angelmartinezcastrojs_dev.books_api.repository;

import com.angelmartinezcastrojs_dev.books_api.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {
    // JpaRepository ya incluye: save(), findById(), findAll(), deleteById(), etc.

    // Spring Boot genera el SQL automáticamente basándose en este nombre:
    List<Book> findByTitleContainingIgnoreCase(String title);

    List<Book> findByAutorContainingIgnoreCase(String autor);

    // Busca libros donde el título coincida Y el autor también coincida
    List<Book> findByTitleContainingIgnoreCaseAndAutorContainingIgnoreCase(String title, String autor);
}
