package com.angelmartinezcastrojs_dev.books_api.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity // Indica a JPA que esta clase es una tabla de la base de datos
@Data // Genera automáticamente Getters, Setters, toString, etc. (Gracias a Lombok)
@NoArgsConstructor // Genera el constructor vacío obligatorio para JPA
@AllArgsConstructor // Genera un constructor con todos los atributos
public class Book {

    @Id // Define la llave primaria
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Hace que el ID sea autoincremental
    private Long id;

    @Column(nullable = false)
    private String title;

    private int pages;

    @ManyToMany(cascade = { CascadeType.PERSIST, CascadeType.MERGE })
    @JoinTable(
            name = "book_author", // Nombra la tabla intermedia automatica
            joinColumns = @JoinColumn(name  = "book_id"), // llave foranea del libro
            inverseJoinColumns = @JoinColumn(name = "author_id") //lave foranea de autor
    )
    @JsonIgnoreProperties("books")
    private List<Author> authors;

    @ManyToOne // Muchos libros pertenecen a una Sola Categoría
    @JoinColumn(name = "category_id") // Crea la llave foránea en la tabla de libros
    @JsonIgnoreProperties("books")
    private Category category;

}
