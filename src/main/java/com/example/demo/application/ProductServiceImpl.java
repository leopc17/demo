package com.example.demo.application;

import com.example.demo.domain.entity.Product;
import com.example.demo.domain.input.ProductServicePort;
import com.example.demo.domain.output.ProductRepositoryPort;
import com.example.demo.infrastructure.adapter.repository.ProductRepositoryAdapter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ProductServiceImpl implements ProductServicePort {

    private final ProductRepositoryAdapter productRepositoryAdapter;

    @Autowired
    public ProductServiceImpl(ProductRepositoryAdapter productRepositoryAdapter) {
        this.productRepositoryAdapter = productRepositoryAdapter;
    }

    @Override
    public Product createProduct(Product product) {
        return productRepositoryAdapter.save(product);
    }

    @Override
    public void deleteById(Integer id) {
        productRepositoryAdapter.deleteById(id);
    }
}
