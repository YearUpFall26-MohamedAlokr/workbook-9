package com.pluralsight.northwind_traders_springboot.Services;

import com.pluralsight.northwind_traders_springboot.Models.Product;
import com.pluralsight.northwind_traders_springboot.Repositories.ProductRepository;
import org.springframework.stereotype.Service;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;


@Service
public class ProductService {

    private ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public List<Product> getAllProducts(){
        return productRepository.findAll();
    }

    public Product getProductByID(Long id){
        return productRepository.findById(id)
                .orElseThrow( () -> new ResponseStatusException
                        (HttpStatus.NOT_FOUND, "Product not found with id: " + id));
    }

    public Product createProduct(Product product) {
        return productRepository.save(product);
    }
    public Product updateProduct(Long id ,Product product) {
        Product old= getProductByID(id);
        old.setName(product.getName());
        old.setCategoryId(product.getCategoryId());
        old.setPrice(product.getPrice());
        return productRepository.save(old);
    }
    public void deleteProduct(Long id) {
        productRepository.deleteById(id);
    }



}