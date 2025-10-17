package com.example.demo.service;

import com.example.demo.model.Product;
import com.example.demo.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    public List<Product> getAll() {
        return productRepository.findAll();
    }

    public List<Product> getAllByTitle(String title) {
        return productRepository.findByTitleContainingIgnoreCase(title);
    }

    public Product create(Product product) {
        return productRepository.save(product);
    }

    public Product getById(Long id) {
        return productRepository.findById(id).orElse(null);
    }

    public Product update(Long id, Product product) {
        return productRepository.findById(id).map(existingProduct -> {
            existingProduct.setTitle(product.getTitle());
            existingProduct.setPrice(product.getPrice());
            return productRepository.save(existingProduct);
        }).orElse(null);
    }

    public boolean deleteById(Long id) {
        if (productRepository.existsById(id)) {
            productRepository.deleteById(id);
            return true;
        }
        return false;
    }
}