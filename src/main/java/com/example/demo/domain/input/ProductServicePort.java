package com.example.demo.domain.input;

import com.example.demo.domain.entity.Product;

public interface ProductServicePort {

    Product createProduct(Product product);
    void deleteById(Integer id);
}
