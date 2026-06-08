package com.angelmartinezcastrojs_dev.books_api.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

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

    @Column(nullable = false)
    private String autor;

    private int pages;
}
