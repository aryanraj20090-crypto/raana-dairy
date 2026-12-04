
package com.raana.dairy.product.controller;

import com.raana.dairy.product.dto.requestdto.ProductCategoryRequest;
import com.raana.dairy.product.dto.responsedto.ProductCategoryResponse;
import com.raana.dairy.product.service.ProductCategoryService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/product-categories")
public class ProductCategoryController {

    private final ProductCategoryService categoryService;

    public ProductCategoryController(
            ProductCategoryService categoryService) {
        this.categoryService = categoryService;
    }

    // Create product category
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ProductCategoryResponse createCategory(
            @Valid @RequestBody ProductCategoryRequest request) {

        return categoryService.createCategory(request);
    }

    // Get all product categories
    @GetMapping
    public List<ProductCategoryResponse> getAllCategories() {

        return categoryService.getAllCategories();
    }

    // Get category by ID
    @GetMapping("/{id}")
    public ProductCategoryResponse getCategoryById(
            @PathVariable UUID id) {

        return categoryService.getCategoryById(id);
    }
}

