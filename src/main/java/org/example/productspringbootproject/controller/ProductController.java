package org.example.productspringbootproject.controller;

// Импорты нужных классов
import jakarta.validation.Valid;
import org.example.productspringbootproject.dto.RequestProductDto;
import org.example.productspringbootproject.dto.ResponseProductDto;
import org.example.productspringbootproject.entity.Category;
import org.example.productspringbootproject.entity.Product;
import org.example.productspringbootproject.service.CategoryService;
import org.example.productspringbootproject.service.EntityService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController // Помечает класс как REST-контроллер — методы будут обрабатывать HTTP-запросы и возвращать JSON
@RequestMapping("/products") // Устанавливает базовый URL для всех методов — /products
public class ProductController {

    // Внедрение сервиса через интерфейс (а не напрямую через реализацию)
    private final EntityService service;
    private final CategoryService categoryService;

    // Конструктор — Spring сам передаст нужную реализацию EntityService
    public ProductController(EntityService service, CategoryService categoryService) {
        this.service = service;
        this.categoryService = categoryService;
    }

    @GetMapping // Обработка GET-запроса: /products
    public List<ResponseProductDto> getAll() {
        // Получаем все продукты и преобразуем их в DTO (чтобы не отдавать лишние поля)
        return service.findAll().stream()
                .map(p -> new ResponseProductDto(p.getId(), p.getName(), p.getPrice(),p.getCategory()))
                .toList();
    }

//    @PostMapping // Обработка POST-запроса: /products
//    public ResponseProductDto add(@Valid @RequestBody RequestProductDto dto) {
//        // Принимаем JSON-данные, создаём объект Product
//        Product product = new Product(null, dto.getName(), dto.getPrice(), new Category());
//
//        // Сохраняем через сервис
//        Product saved = service.addProduct(product);
//
//        // Возвращаем данные в виде DTO (например, клиенту в ответ)
//        return new ResponseProductDto(saved.getId(), saved.getName(), saved.getPrice());
//    }

    @PostMapping
    public ResponseProductDto add(@RequestBody @Valid RequestProductDto dto) {
        // Получаем категорию по id, выбрасываем исключение, если не найдена
        Category category = categoryService.findById(dto.getCategoryId())
                .orElseThrow(() -> new RuntimeException("Category not found"));

        // Создаём продукт с категорией
        Product product = new Product(null, dto.getName(), dto.getPrice(), category);

        Product saved = service.addProduct(product);

        return new ResponseProductDto(saved.getId(), saved.getName(), saved.getPrice(), saved.getCategory());
    }

    @GetMapping("/{id}") // Обработка GET-запроса: /products/1
    public ResponseEntity<ResponseProductDto> getById(@PathVariable Integer id) {
        // Ищем продукт по ID
        return service.findById(id)
                .map(p -> new ResponseProductDto(p.getId(), p.getName(), p.getPrice(), p.getCategory())) // если найден — оборачиваем в DTO
                .map(ResponseEntity::ok) // и возвращаем 200 OK
                .orElse(ResponseEntity.notFound().build()); // если не найден — 404 Not Found
    }

    @DeleteMapping("/{id}") // Обработка DELETE-запроса: /products/1
    public void delete(@PathVariable Integer id) {
        // Просто удаляем по id
        service.deleteById(id);
    }
}
