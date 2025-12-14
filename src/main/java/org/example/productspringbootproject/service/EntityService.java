package org.example.productspringbootproject.service;

import org.example.productspringbootproject.entity.Product;

import java.util.List;
import java.util.Optional;

public interface EntityService {
    List<Product> findAll();
    Product addProduct(Product product);
    Optional<Product> findById(Integer id);
    List<Product> findByName (String name);
    void  deleteById (Integer id);
}
