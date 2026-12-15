package com.rubikshop.rubikshopapi.repository;

import com.rubikshop.rubikshopapi.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Integer>{
}
