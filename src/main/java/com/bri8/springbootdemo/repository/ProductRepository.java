package com.bri8.springbootdemo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.bri8.springbootdemo.entity.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {
}