package com.rubikshop.rubikshopapi.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Positive;
import java.time.LocalDateTime;

@Entity
@Table(name = "products")
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false, length = 100)
    private String name;

    @Column(nullable = false, length = 50)
    private String category;

    @Column(nullable = false, length = 30)
    private String brand;

    @Positive
    @Column(nullable = false)
    private Integer price;

    @Column(nullable = false, unique = true, length = 50)
    private String sku;

    @Min(0)
    @Column(nullable = false)
    private Integer stock = 0;

    @Column(insertable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(insertable = false, updatable = false)
    private LocalDateTime updatedAt;

    protected Product() {
    }

    public Product(String name, String category, String brand, Integer price, String sku, Integer stock) {
        this.name = name;
        this.category = category;
        this.brand = brand;
        this.price = price;
        this.sku = sku;
        this.stock = stock;
    }

    public Integer getId() { return id; }
    public String getName() { return name; }
    public String getCategory() { return category; }
    public String getBrand() { return brand; }
    public Integer getPrice() { return price; }
    public String getSku() { return sku; }
    public Integer getStock() { return stock; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public LocalDateTime getUpdatedAt() { return updatedAt; }

}
