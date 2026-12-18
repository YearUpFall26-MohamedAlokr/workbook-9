package com.pluralsight.northwind_traders_springboot.Controllers;

import com.pluralsight.northwind_traders_springboot.Models.Product;
import com.pluralsight.northwind_traders_springboot.Services.ProductService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.util.List;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

class ProductControllerTest {

    private MockMvc mockMvc;
    private ProductService productService;
    private Product product;

    @BeforeEach
    void setUp() {

        productService = mock(ProductService.class);

        ProductController productController =
                new ProductController(productService);

        mockMvc = MockMvcBuilders
                .standaloneSetup(productController)
                .build();

        product = new Product(
                1L,
                "Chai",
                1L,
                new BigDecimal("18.00")
        );
    }

    // TEST 1: GET ALL PRODUCTS
    @Test
    void testGetAllProducts() throws Exception {

        when(productService.getAllProducts())
                .thenReturn(List.of(product));

        mockMvc.perform(get("/api/products"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].name").value("Chai"))
                .andExpect(jsonPath("$[0].productId").value(1));
    }

    // TEST 2: GET PRODUCT BY ID
    @Test
    void testGetProductById() throws Exception {

        when(productService.getProductByID(1L))
                .thenReturn(product);

        mockMvc.perform(get("/api/products/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Chai"))
                .andExpect(jsonPath("$.price").value(18.00));
    }

    // TEST 3: PRODUCT NOT FOUND
    @Test
    void testGetProductByIdNotFound() throws Exception {

        when(productService.getProductByID(99L))
                .thenThrow(new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Product not found"
                ));

        mockMvc.perform(get("/api/products/99"))
                .andExpect(status().isNotFound());
    }

    // TEST 4: CREATE PRODUCT
    @Test
    void testCreateProduct() throws Exception {

        when(productService.createProduct(any(Product.class)))
                .thenReturn(product);

        String json = """
                {
                    "name": "Chai",
                    "categoryId": 1,
                    "price": 18.00
                }
                """;

        mockMvc.perform(post("/api/products")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Chai"));

        verify(productService, times(1))
                .createProduct(any(Product.class));
    }

    // TEST 5: UPDATE PRODUCT
    @Test
    void testUpdateProduct() throws Exception {

        Product updatedProduct = new Product(
                1L,
                "Updated Chai",
                2L,
                new BigDecimal("25.00")
        );

        when(productService.updateProduct(eq(1L), any(Product.class)))
                .thenReturn(updatedProduct);

        String json = """
                {
                    "name": "Updated Chai",
                    "categoryId": 2,
                    "price": 25.00
                }
                """;

        mockMvc.perform(put("/api/products/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Updated Chai"))
                .andExpect(jsonPath("$.price").value(25.00));
    }

    // TEST 6: DELETE PRODUCT
    @Test
    void testDeleteProduct() throws Exception {

        mockMvc.perform(delete("/api/products/1"))
                .andExpect(status().isNoContent());

        verify(productService, times(1))
                .deleteProduct(1L);
    }
}