package com.angelmartinezcastrojs_dev.books_api.controller;

import com.angelmartinezcastrojs_dev.books_api.model.Book;
import com.angelmartinezcastrojs_dev.books_api.repository.BookRepository;
import com.angelmartinezcastrojs_dev.books_api.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/books")
public class BookController {

    @Autowired // Inyecta automáticamente el repositorio para usarlo aquí
    private BookRepository bookRepository;

    @Autowired
    private BookService bookService;

    // 1. obtener todos los libros (Read)
    @GetMapping
    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    // 2.obtener un libro por id
    @GetMapping("/{id}")
    public ResponseEntity<Book> getById(@PathVariable Long id) {
        return bookRepository.findById(id)
                .map(book -> ResponseEntity.ok().body(book))
                .orElse(ResponseEntity.notFound().build());
    }

    // URL: GET http://localhost:8080/api/libros/buscar
    @GetMapping("/search")
    public ResponseEntity<List<Book>> searchBook(
            @RequestParam(required = false) String title,
            @RequestParam(required = false) String autor) {

        List<Book> resultado = bookService.searchWithFilters(title, autor);
        return ResponseEntity.ok(resultado);
    }

    // 3. crear un nuevo libro
    @PostMapping
    public Book createBook(@RequestBody Book book) {
        return bookRepository.save(book);
    }

    // 4.Actualizar un libro
    @PutMapping("/{id}")
    public ResponseEntity<Book> updateBook(@PathVariable Long id, @RequestBody Book bookDetails) {
        return bookRepository.findById(id)
                .map(book -> {
                    book.setTitle(bookDetails.getTitle());
                    book.setAutor(bookDetails.getAutor());
                    book.setPages(bookDetails.getPages());
                    Book updatedBook = bookRepository.save(book);
                    return ResponseEntity.ok().body(updatedBook);
                }).orElse(ResponseEntity.notFound().build());
    }

    // 5.Elimina un libro
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBook(@PathVariable Long id) {
        return bookRepository.findById(id)
                .map(book -> {
                    bookRepository.delete(book);
                    return ResponseEntity.ok().<Void>build();
                }).orElse(ResponseEntity.notFound().build());
    }
}
