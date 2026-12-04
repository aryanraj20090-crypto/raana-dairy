

package com.raana.dairy.product.service;

import com.raana.dairy.product.dto.ProductCategoryRequest;
import com.raana.dairy.product.dto.ProductCategoryResponse;

import java.util.List;
import java.util.UUID;

public interface ProductCategoryService {

    ProductCategoryResponse createCategory(ProductCategoryRequest request);

    List<ProductCategoryResponse> getAllCategories();

    ProductCategoryResponse getCategoryById(UUID id);
}


