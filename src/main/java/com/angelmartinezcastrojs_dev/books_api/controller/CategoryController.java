package com.angelmartinezcastrojs_dev.books_api.controller;

import com.angelmartinezcastrojs_dev.books_api.model.Category;
import com.angelmartinezcastrojs_dev.books_api.repository.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/category")
public class CategoryController {

    @Autowired
    private CategoryRepository categoryRepository;

    @GetMapping
    public List<Category> getAll(){
        return categoryRepository.findAll();
    }

    @PostMapping
    public Category createCategory(@RequestBody Category category) {
        return categoryRepository.save(category);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Category> updateCategory(@PathVariable Long id, @RequestBody Category categoryEdited) {
        return categoryRepository.findById(id)
                .map(categoryFound -> {
                    categoryFound.setName(categoryEdited.getName());

                    Category newCategory = categoryRepository.save(categoryFound);
                    return ResponseEntity.ok().body(newCategory);
                }).orElse(ResponseEntity.notFound().build());
    }

}
