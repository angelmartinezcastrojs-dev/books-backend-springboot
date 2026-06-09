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

    // 2. Buscar solo por nombre de autor (El nuevo que agregamos)
    List<Book> findByAuthorsNameContainingIgnoreCase(String authorName);

    // 3. Buscar por Título Y por Nombre de Autor (La versión corregida combinada)
    List<Book> findByTitleContainingIgnoreCaseAndAuthorsNameContainingIgnoreCase(String title, String authorName);
}
