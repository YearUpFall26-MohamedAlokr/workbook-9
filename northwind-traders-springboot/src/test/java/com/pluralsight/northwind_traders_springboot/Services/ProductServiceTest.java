package com.pluralsight.northwind_traders_springboot.Services;

import com.pluralsight.northwind_traders_springboot.Models.Product;
import com.pluralsight.northwind_traders_springboot.Repositories.ProductRepository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProductServiceTest {

    @Mock
    private ProductRepository productRepository;

    @InjectMocks
    private ProductService productService;

    private Product product;

    @BeforeEach
    void setUp() {
        product = new Product(
                1L,
                "Chai",
                1L,
                new BigDecimal("18.00")
        );
    }

    @Test
    void testGetAllProducts() {

        when(productRepository.findAll())
                .thenReturn(List.of(product));

        List<Product> products = productService.getAllProducts();

        assertEquals(1, products.size());
        assertEquals("Chai", products.get(0).getName());

        verify(productRepository).findAll();
    }

    @Test
    void testGetProductById() {

        when(productRepository.findById(1L))
                .thenReturn(Optional.of(product));

        Product result = productService.getProductByID(1L);

        assertNotNull(result);
        assertEquals("Chai", result.getName());
        assertEquals(1L, result.getProductId());
    }

    @Test
    void testGetProductByIdNotFound() {

        when(productRepository.findById(99L))
                .thenReturn(Optional.empty());

        ResponseStatusException exception =
                assertThrows(
                        ResponseStatusException.class,
                        () -> productService.getProductByID(99L)
                );

        assertEquals(HttpStatus.NOT_FOUND, exception.getStatusCode());
    }

    @Test
    void testCreateProduct() {

        when(productRepository.save(product))
                .thenReturn(product);

        Product result = productService.createProduct(product);

        assertNotNull(result);
        assertEquals("Chai", result.getName());

        verify(productRepository).save(product);
    }

    @Test
    void testUpdateProduct() {

        Product updatedProduct = new Product(
                1L,
                "Updated Chai",
                2L,
                new BigDecimal("25.00")
        );

        when(productRepository.findById(1L))
                .thenReturn(Optional.of(product));

        when(productRepository.save(any(Product.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        Product result =
                productService.updateProduct(1L, updatedProduct);

        assertEquals("Updated Chai", result.getName());
        assertEquals(2L, result.getCategoryId());
        assertEquals(new BigDecimal("25.00"), result.getPrice());

        verify(productRepository).save(product);
    }

    @Test
    void testDeleteProduct() {

        productService.deleteProduct(1L);

        verify(productRepository).deleteById(1L);
    }
}