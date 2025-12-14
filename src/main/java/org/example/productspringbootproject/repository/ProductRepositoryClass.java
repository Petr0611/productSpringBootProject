package org.example.productspringbootproject.repository;

import org.example.productspringbootproject.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;


@Repository
public interface ProductRepositoryClass extends JpaRepository<Product, Integer> {

List<Product> findByName(String name);
List<Product> findByPrice(Double price);

}







//public class ProductRepositoryClass implements ProductRepository {
//
//    private final List<Product> products;
//    private Integer idProductCounter;
//
//    public ProductRepositoryClass() {
//        this.products = new ArrayList<>();
//        this.idProductCounter = 0;
//    }
//
//    @Override
//    public List<Product> findAll() {
//        return products;
//    }
//
//    @Override
//    public Product add(Product product) {
//        product.setId(++idProductCounter);
//        products.add(product);
//        return product;
//    }
//
//    @Override
//    public Optional<Product> findById(Integer id) {
//        return products.stream().filter(product -> product.getId().equals(id)).findFirst();
//    }
//
//    @Override
//    public List<Product> findByName(String name) {
//        return products.stream().filter(product -> product.getName().equalsIgnoreCase(name)).toList();
//    }
//
//    @Override
//    public void deleteById(Integer id) {
//        products.removeIf(product -> product.getId().equals(id));
//    }
//}

