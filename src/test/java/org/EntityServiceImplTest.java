package org;

import org.example.productspringbootproject.entity.Category;
import org.example.productspringbootproject.entity.Product;
import org.example.productspringbootproject.repository.ProductRepositoryClass;
import org.example.productspringbootproject.service.EntityServiceImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

@ExtendWith(MockitoExtension.class)
public class EntityServiceImplTest {

    @Mock
    private ProductRepositoryClass productRepository;

    @InjectMocks
    private EntityServiceImpl productService;

    @Test
    void testAddProduct() {
        Product product = new Product(null, "Milk", 100.0, new Category(1, "Молочка"));
        Product savedProduct = new Product(1, "Milk", 100.0, product.getCategory());

        when(productRepository.save(product)).thenReturn(savedProduct);

        Product result = productService.addProduct(product);

        assertNotNull(result);
        assertEquals(1, result.getId());
        assertEquals("Milk", result.getName());
        verify(productRepository).save(product);
    }

    @Test
    void testFindById() {
        Product product = new Product(1, "Apple", 50.0, new Category(2, "Овощи"));
        when(productRepository.findById(1)).thenReturn(Optional.of(product));

        Optional<Product> result = productService.findById(1);

        assertTrue(result.isPresent());
        assertEquals("Apple", result.get().getName());
        verify(productRepository).findById(1);
    }

    @Test
    void testFindAll() {
        when(productRepository.findAll()).thenReturn(List.of(
                new Product(1, "Apple", 50.0, null),
                new Product(2, "Meat", 150.0, null)
        ));

        List<Product> products = productService.findAll();

        assertEquals(2, products.size());
        verify(productRepository).findAll();
    }
}
