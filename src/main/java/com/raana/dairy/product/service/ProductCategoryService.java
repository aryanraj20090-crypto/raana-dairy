

package com.raana.dairy.product.service;

import com.raana.dairy.product.dto.requestdto.ProductCategoryRequest;
import com.raana.dairy.product.dto.responsedto.ProductCategoryResponse;

import java.util.List;
import java.util.UUID;

public interface ProductCategoryService {

    ProductCategoryResponse createCategory(ProductCategoryRequest request);

    List<ProductCategoryResponse> getAllCategories();

    ProductCategoryResponse getCategoryById(UUID id);
}


