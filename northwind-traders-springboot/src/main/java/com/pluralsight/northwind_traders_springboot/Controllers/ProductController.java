package com.pluralsight.northwind_traders_springboot.Controllers;

import com.pluralsight.northwind_traders_springboot.Models.Product;
import com.pluralsight.northwind_traders_springboot.Services.ProductService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping
    public ResponseEntity<List<Product>> getAllProducts(){
        return ResponseEntity.ok(productService.getAllProducts()) ;
    }
    @GetMapping("/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable Long id) {
        Product product = productService.getProductByID(id);
        return ResponseEntity.ok(product);
    }
    @PostMapping
    public ResponseEntity<Product> createProduct(@RequestBody Product product){
        Product created=productService.createProduct(product);
        return ResponseEntity.ok(productService.createProduct(product));
    }


}