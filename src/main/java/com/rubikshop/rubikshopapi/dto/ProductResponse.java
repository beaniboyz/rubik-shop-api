package com.rubikshop.rubikshopapi.dto;

import com.rubikshop.rubikshopapi.entity.Product;

public record ProductResponse(
        Integer id,
        String name,
        String category,
        String brand,
        Integer price,
        String sku,
        Integer stock
) {
    public static ProductResponse from(Product product) {
        return new ProductResponse(
                product.getId(),
                product.getName(),
                product.getCategory(),
                product.getBrand(),
                product.getPrice(),
                product.getSku(),
                product.getStock()
        );
    }
}
