package com.angelmartinezcastrojs_dev.books_api.exception;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@ControllerAdvice // Le dice a Spring que escuche los errores de todos los controladores
public class GlobalExceptionHandler {

    // 1. CAPTURA JSONs MAL FORMADOS (Ej: mandar un string en lugar de un objeto)
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<Map<String, Object>> handleInvalidJson(HttpMessageNotReadableException ex) {
        Map<String, Object> body = new HashMap<>();
        body.put("timestamp", LocalDateTime.now());
        body.put("status", 400);
        body.put("error", "Bad Request");
        body.put("message", "El formato del cuerpo JSON es inválido o contiene tipos de datos incorrectos.");

        return ResponseEntity.badRequest().body(body);
    }

    // 2. CAPTURA ERRORES DE BASE DE DATOS (Ej: violar restricciones de llaves foráneas o NOT NULL)
    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<Map<String, Object>> handleDatabaseViolation(DataIntegrityViolationException ex) {
        Map<String, Object> body = new HashMap<>();
        body.put("timestamp", LocalDateTime.now());
        body.put("status", 400);
        body.put("error", "Bad Request / Data Integrity");
        body.put("message", "Error de consistencia en los datos. Verifica que los IDs de categoría/autores existan y no sean nulos.");

        return ResponseEntity.badRequest().body(body);
    }

    // 3. CAPTURA ERRORES DE VALIDACIÓN (Ej: @NotBlank, @Email en DTOs)
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, Object>> handleValidationExceptions(MethodArgumentNotValidException ex) {
        Map<String, Object> body = new HashMap<>();
        body.put("timestamp", LocalDateTime.now());
        body.put("status", 400);
        body.put("error", "Validation Error");
        
        Map<String, String> errors = new HashMap<>();
        ex.getBindingResult().getFieldErrors().forEach(error -> 
            errors.put(error.getField(), error.getDefaultMessage()));
        
        body.put("message", "Hubo errores de validación en los campos");
        body.put("errors", errors);

        return ResponseEntity.badRequest().body(body);
    }

    // 4. CAPTURA USUARIO YA EXISTENTE
    @ExceptionHandler(UserAlreadyExistsException.class)
    public ResponseEntity<Map<String, Object>> handleUserAlreadyExists(UserAlreadyExistsException ex) {
        Map<String, Object> body = new HashMap<>();
        body.put("timestamp", LocalDateTime.now());
        body.put("status", 409); // Conflict
        body.put("error", "Conflict");
        body.put("message", ex.getMessage());

        return ResponseEntity.status(409).body(body);
    }
}
