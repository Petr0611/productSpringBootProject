package org.example.productspringbootproject.controller;

import jakarta.validation.Valid;
import org.example.productspringbootproject.entity.Category;
import org.example.productspringbootproject.service.CategoryService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/categories")
public class CategoryController {

    private final CategoryService service;

    public CategoryController(CategoryService service) {
        this.service = service;
    }
@GetMapping
    public List<Category> getAll() {
        return service.findAll();
}

@PostMapping
    public Category add(@Valid @RequestBody Category category) {
        return service.save(category);
}

    @GetMapping("/{id}")
    public ResponseEntity<Category> getById(@PathVariable Integer id) {
        return service.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

}
