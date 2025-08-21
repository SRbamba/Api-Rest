package org.example.service;

import org.example.entity.Product;
import org.springframework.http.ResponseEntity;

import java.util.List;

public interface ProductService {
    //create
    Product createProduct(Product product);

    //read
    List<Product> getAllProducts();
    Object getProductById(Long productId);

    //update
    Product updateProduct(Long productId, Product product);

    //delete
    public ResponseEntity<String> deleteProductById(Long productId);
}
