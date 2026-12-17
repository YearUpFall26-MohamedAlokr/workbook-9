package com.pluralsight.northwind_traders_springboot.Models;

import jakarta.persistence.*;

import java.math.BigDecimal;


@Entity
@Table(name="products")
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ProductID")
    private Long productId;


    @Column(name = "ProductName")
    private String name;

    @Column(name = "CategoryID")
    private Long categoryId;


    @Column(name = "UnitPrice")
    private BigDecimal price;


    public Product(){

    }

    public Product(Long productId, String name, Long categoryId, BigDecimal price) {
        this.productId = productId;
        this.name = name;
        this.categoryId = categoryId;
        this.price = price;
    }

    public Long getProductId() {
        return productId;
    }

    public void setProductId(Long productId) {
        this.productId = productId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Long getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(Long categoryId) {
        this.categoryId = categoryId;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }
}