package org.example.productspringbootproject.service;

import org.example.productspringbootproject.entity.Product;
import org.example.productspringbootproject.repository.ProductRepositoryClass;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
@Service
public class EntityServiceImpl implements EntityService {

    private final ProductRepositoryClass repository;

    public EntityServiceImpl(ProductRepositoryClass repository) {
        this.repository = repository;
    }

    @Override
    public List<Product> findAll() {
        return repository.findAll();
    }

    @Override
    public Product addProduct(Product product) {
        return repository.save(product);
    }

    @Override
    public Optional<Product> findById(Integer id) {
        return repository.findById(id);
    }

    @Override
    public List<Product> findByName(String name) {
        return repository.findByName(name);
    }

    @Override
    public void deleteById(Integer id) {
        repository.deleteById(id);
    }
}

