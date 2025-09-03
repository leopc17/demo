package com.example.demo.domain.output;

import com.example.demo.domain.entity.Product;

public interface ProductRepositoryPort {

    Product save(Product product);
    void deleteById(Integer id);
}
