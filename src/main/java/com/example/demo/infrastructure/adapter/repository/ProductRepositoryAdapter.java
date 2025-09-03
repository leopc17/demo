package com.example.demo.infrastructure.adapter.repository;

import com.example.demo.domain.entity.Product;
import com.example.demo.domain.output.ProductRepositoryPort;
import com.example.demo.infrastructure.entity.ProductEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

@Repository
public class ProductRepositoryAdapter implements ProductRepositoryPort {

    private final ProductJpaRepository productJpaRepository;

    @Autowired
    public ProductRepositoryAdapter(ProductJpaRepository productJpaRepository) {
        this.productJpaRepository = productJpaRepository;
    }

    @Override
    public Product save(Product product) {
        return toProduct(productJpaRepository.save(toProductEntity(product)));
    }

    @Override
    public void deleteById(Integer id) {
        productJpaRepository.deleteById(id);
    }

    private ProductEntity toProductEntity(Product p) {
        return new ProductEntity(p.getId(), p.getName());
    }

    private Product toProduct(ProductEntity p) {
        return new Product(p.getId(), p.getName());
    }
}
