
package com.raana.dairy.product.serviceImpl;

import com.raana.dairy.product.dto.requestdto.ProductRequest;
import com.raana.dairy.product.dto.responsedto.ProductResponse;
import com.raana.dairy.product.entity.Product;
import com.raana.dairy.product.entity.ProductCategory;
import com.raana.dairy.product.repository.ProductCategoryRepository;
import com.raana.dairy.product.repository.ProductRepository;
import com.raana.dairy.product.service.ProductService;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@Transactional
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    private final ProductCategoryRepository categoryRepository;

    public ProductServiceImpl(
            ProductRepository productRepository,
            ProductCategoryRepository categoryRepository) {
        this.productRepository = productRepository;
        this.categoryRepository = categoryRepository;
    }

    @Override
    public ProductResponse createProduct(ProductRequest request) {

        ProductCategory category = categoryRepository.findById(request.categoryId())
                .orElseThrow(() -> new IllegalArgumentException(
                        "Product category not found: " + request.categoryId()));

        if (!category.isActive()) {
            throw new IllegalArgumentException(
                    "Cannot create a product under an inactive category");
        }

        String productName = request.name().trim();

        if (productRepository.existsByNameIgnoreCaseAndCategoryId(
                productName, request.categoryId())) {
            throw new IllegalArgumentException(
                    "Product already exists in this category: " + productName);
        }

        Product product = new Product();
        product.setCategory(category);
        product.setName(productName);
        product.setDescription(request.description());

        Product savedProduct = productRepository.save(product);

        return mapToResponse(savedProduct);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProductResponse> getAllProducts() {
        return productRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public ProductResponse getProductById(UUID id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Product not found: " + id));

        return mapToResponse(product);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProductResponse> getProductsByCategory(UUID categoryId) {

        if (!categoryRepository.existsById(categoryId)) {
            throw new IllegalArgumentException(
                    "Product category not found: " + categoryId);
        }

        return productRepository.findAllByCategoryId(categoryId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    private ProductResponse mapToResponse(Product product) {
        return new ProductResponse(
                product.getId(),
                product.getCategory().getId(),
                product.getCategory().getName(),
                product.getName(),
                product.getDescription(),
                product.isActive(),
                product.getCreatedAt(),
                product.getUpdatedAt()
        );
    }


  @Override
  public ProductResponse updateProduct(UUID id, ProductRequest request) {

    Product product = productRepository.findById(id)
            .orElseThrow(() -> new IllegalArgumentException(
                    "Product not found: " + id));

    ProductCategory category = categoryRepository.findById(request.categoryId())
            .orElseThrow(() -> new IllegalArgumentException(
                    "Product category not found: " + request.categoryId()));

    if (!category.isActive()) {
        throw new IllegalArgumentException(
                "Cannot assign a product to an inactive category");
    }

    String productName = request.name().trim();

    boolean duplicateExists =
            productRepository.existsByNameIgnoreCaseAndCategoryId(
                    productName, request.categoryId());

    if (duplicateExists
            && (!product.getCategory().getId().equals(request.categoryId())
            || !product.getName().equalsIgnoreCase(productName))) {

        throw new IllegalArgumentException(
                "Another product with this name already exists in the category");
    }

    product.setCategory(category);
    product.setName(productName);
    product.setDescription(request.description());

    Product updatedProduct = productRepository.save(product);

    return mapToResponse(updatedProduct);
  }

    @Override
    public void deactivateProduct(UUID id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Product not found: " + id));

        if (!product.isActive()) {
            throw new IllegalArgumentException(
                    "Product is already inactive: " + id);
        }

        product.setActive(false);
        productRepository.save(product);
    }
}

