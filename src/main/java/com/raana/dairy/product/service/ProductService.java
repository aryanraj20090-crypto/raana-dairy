
package com.raana.dairy.product.service;

import com.raana.dairy.product.dto.requestdto.ProductRequest;
import com.raana.dairy.product.dto.responsedto.ProductResponse;

import java.util.List;
import java.util.UUID;

public interface ProductService {

    ProductResponse createProduct(ProductRequest request);

    List<ProductResponse> getAllProducts();

    ProductResponse getProductById(UUID id);

    List<ProductResponse> getProductsByCategory(UUID categoryId);

    ProductResponse updateProduct(UUID id, ProductRequest request);

    void deactivateProduct(UUID id);
}

