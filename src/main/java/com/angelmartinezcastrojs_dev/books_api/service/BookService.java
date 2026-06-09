package com.angelmartinezcastrojs_dev.books_api.service;

import com.angelmartinezcastrojs_dev.books_api.model.Book;
import com.angelmartinezcastrojs_dev.books_api.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service // Le dice a Spring que esta clase maneja lógica de negocio
public class BookService {

    @Autowired
    private BookRepository bookRepository;

    public List<Book> searchWithFilters(String title, String autor) {
        // Caso 1: Enviaron ambos filtros
        if (title != null && autor != null) {
            return bookRepository.findByTitleContainingIgnoreCaseAndAuthorsNameContainingIgnoreCase(title, autor);
        }
        // Caso 2: Solo enviaron el título
        if (title != null) {
            return bookRepository.findByTitleContainingIgnoreCase(title);
        }
        // Caso 3: Solo enviaron el autor
        if (autor != null) {
            return bookRepository.findByAuthorsNameContainingIgnoreCase(autor);
        }
        // Caso 4: No enviaron nada, regresamos lista vacía o podrías regresar todo
        return List.of();
    }

    public List<Book> searchByAutor(String autor) {
        if ( autor == null || autor.trim().isEmpty()) {
            return List.of();
        }

        return bookRepository.findByAuthorsNameContainingIgnoreCase(autor);
    }
}
