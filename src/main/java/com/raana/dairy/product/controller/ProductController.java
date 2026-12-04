
package com.raana.dairy.product.controller;

import com.raana.dairy.product.dto.requestdto.ProductRequest;
import com.raana.dairy.product.dto.responsedto.ProductResponse;
import com.raana.dairy.product.service.ProductService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ProductResponse createProduct(
            @Valid @RequestBody ProductRequest request) {
        return productService.createProduct(request);
    }

    @GetMapping
    public List<ProductResponse> getAllProducts() {
        return productService.getAllProducts();
    }

    @GetMapping("/{id}")
    public ProductResponse getProductById(@PathVariable UUID id) {
        return productService.getProductById(id);
    }

    @GetMapping("/category/{categoryId}")
    public List<ProductResponse> getProductsByCategory(
            @PathVariable UUID categoryId) {
        return productService.getProductsByCategory(categoryId);
    }

     @PutMapping("/{id}")
     public ProductResponse updateProduct( @PathVariable UUID id,
        @Valid @RequestBody ProductRequest request) {

       return productService.updateProduct(id, request);
    }

    @PatchMapping("/{id}/deactivate")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deactivateProduct(@PathVariable UUID id) {
        productService.deactivateProduct(id);
    }
}

