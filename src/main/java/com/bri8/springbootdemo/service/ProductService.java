package com.bri8.springbootdemo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.bri8.springbootdemo.entity.Product;
import com.bri8.springbootdemo.repository.ProductRepository;

@Service
public class ProductService {
    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public List<Product> findAll() { return productRepository.findAll(); }
    public Product findById(Long id) { return productRepository.findById(id).orElse(null); }
    public Product save(Product product) { return productRepository.save(product); }
    public void deleteById(Long id) { productRepository.deleteById(id); }
}