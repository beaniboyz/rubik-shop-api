package com.rubikshop.rubikshopapi.service;

import com.rubikshop.rubikshopapi.dto.ProductResponse;
import com.rubikshop.rubikshopapi.entity.Product;
import com.rubikshop.rubikshopapi.exception.ProductNotFoundException;
import com.rubikshop.rubikshopapi.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {
    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public List<ProductResponse> getAll() {
        return productRepository.findAll().stream().map(ProductResponse::from).toList();
    }

    public Product getById(Integer id) {
        return productRepository.findById(id).orElseThrow(() -> new ProductNotFoundException(id));
    }
}
