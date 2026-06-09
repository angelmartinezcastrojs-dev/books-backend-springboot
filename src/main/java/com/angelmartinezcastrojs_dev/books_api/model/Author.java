package com.angelmartinezcastrojs_dev.books_api.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Author {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @ManyToMany(mappedBy = "authors") // Indica que la relación la mapea el campo 'autores' en la clase Libro
    @JsonIgnoreProperties("authors") // Evita bucles infinitos al serializar a JSON
    private List<Book> books;
}
