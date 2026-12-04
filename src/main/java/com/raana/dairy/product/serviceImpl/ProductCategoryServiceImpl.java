
package com.raana.dairy.product.serviceImpl;

import com.raana.dairy.product.dto.requestdto.ProductCategoryRequest;
import com.raana.dairy.product.dto.responsedto.ProductCategoryResponse;
import com.raana.dairy.product.entity.ProductCategory;
import com.raana.dairy.product.repository.ProductCategoryRepository;
import com.raana.dairy.product.service.ProductCategoryService;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@Transactional
public class ProductCategoryServiceImpl implements ProductCategoryService {

    private final ProductCategoryRepository categoryRepository;

    public ProductCategoryServiceImpl(
            ProductCategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    @Override
    public ProductCategoryResponse createCategory(
            ProductCategoryRequest request) {

        String categoryName = request.name().trim();

        if (categoryRepository.existsByNameIgnoreCase(categoryName)) {
            throw new IllegalArgumentException(
                    "Product category already exists: " + categoryName);
        }

        ProductCategory category = new ProductCategory();
        category.setName(categoryName);
        category.setDescription(request.description());

        ProductCategory savedCategory = categoryRepository.save(category);

        return mapToResponse(savedCategory);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProductCategoryResponse> getAllCategories() {
        return categoryRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public ProductCategoryResponse getCategoryById(UUID id) {
        ProductCategory category = categoryRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Product category not found: " + id));

        return mapToResponse(category);
    }

    private ProductCategoryResponse mapToResponse(ProductCategory category) {
        return new ProductCategoryResponse(
                category.getId(),
                category.getName(),
                category.getDescription(),
                category.isActive(),
                category.getCreatedAt(),
                category.getUpdatedAt()
        );
    }
}

