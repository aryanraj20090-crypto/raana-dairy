
package com.raana.dairy.product.serviceImpl;

import com.raana.dairy.product.dto.requestdto.ProductSkuRequest;
import com.raana.dairy.product.dto.responsedto.ProductSkuResponse;
import com.raana.dairy.product.entity.Product;
import com.raana.dairy.product.entity.ProductSku;
import com.raana.dairy.product.repository.ProductRepository;
import com.raana.dairy.product.repository.ProductSkuRepository;
import com.raana.dairy.product.service.ProductSkuService;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@Transactional
public class ProductSkuServiceImpl implements ProductSkuService {

    private final ProductSkuRepository productSkuRepository;
    private final ProductRepository productRepository;

    public ProductSkuServiceImpl(
            ProductSkuRepository productSkuRepository,
            ProductRepository productRepository) {
        this.productSkuRepository = productSkuRepository;
        this.productRepository = productRepository;
    }

    @Override
    public ProductSkuResponse createSku(ProductSkuRequest request) {

        Product product = getActiveProduct(request.productId());

        String skuCode = request.skuCode().trim().toUpperCase();

        if (productSkuRepository.existsBySkuCodeIgnoreCase(skuCode)) {
            throw new IllegalArgumentException(
                    "SKU code already exists: " + skuCode);
        }

        ProductSku sku = new ProductSku();
        sku.setProduct(product);
        sku.setSkuCode(skuCode);
        sku.setVariantName(request.variantName().trim());
        sku.setNetQuantity(request.netQuantity());
        sku.setUnitOfMeasure(request.unitOfMeasure().trim().toUpperCase());
        sku.setSellingPrice(request.sellingPrice());
        sku.setShelfLifeDays(request.shelfLifeDays());

        return mapToResponse(productSkuRepository.save(sku));
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProductSkuResponse> getAllSkus() {
        return productSkuRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public ProductSkuResponse getSkuById(UUID id) {
        ProductSku sku = productSkuRepository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException("SKU not found: " + id));

        return mapToResponse(sku);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProductSkuResponse> getSkusByProduct(UUID productId) {

        if (!productRepository.existsById(productId)) {
            throw new IllegalArgumentException(
                    "Product not found: " + productId);
        }

        return productSkuRepository.findAllByProductId(productId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public ProductSkuResponse updateSku(UUID id, ProductSkuRequest request) {

        ProductSku sku = productSkuRepository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException("SKU not found: " + id));

        Product product = getActiveProduct(request.productId());

        String skuCode = request.skuCode().trim().toUpperCase();

        if (productSkuRepository
                .existsBySkuCodeIgnoreCaseAndIdNot(skuCode, id)) {
            throw new IllegalArgumentException(
                    "SKU code already exists: " + skuCode);
        }

        sku.setProduct(product);
        sku.setSkuCode(skuCode);
        sku.setVariantName(request.variantName().trim());
        sku.setNetQuantity(request.netQuantity());
        sku.setUnitOfMeasure(request.unitOfMeasure().trim().toUpperCase());
        sku.setSellingPrice(request.sellingPrice());
        sku.setShelfLifeDays(request.shelfLifeDays());

        return mapToResponse(productSkuRepository.save(sku));
    }

    @Override
    public void deactivateSku(UUID id) {

        ProductSku sku = productSkuRepository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException("SKU not found: " + id));

        if (!sku.isActive()) {
            throw new IllegalArgumentException(
                    "SKU is already inactive: " + id);
        }

        sku.setActive(false);
        productSkuRepository.save(sku);
    }

    private Product getActiveProduct(UUID productId) {

        Product product = productRepository.findById(productId)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Product not found: " + productId));

        if (!product.isActive()) {
            throw new IllegalArgumentException(
                    "Cannot create or assign a SKU to an inactive product");
        }

        return product;
    }

    private ProductSkuResponse mapToResponse(ProductSku sku) {

        return new ProductSkuResponse(
                sku.getId(),
                sku.getProduct().getId(),
                sku.getProduct().getName(),
                sku.getSkuCode(),
                sku.getVariantName(),
                sku.getNetQuantity(),
                sku.getUnitOfMeasure(),
                sku.getSellingPrice(),
                sku.getShelfLifeDays(),
                sku.isActive(),
                sku.getCreatedAt(),
                sku.getUpdatedAt()
        );
    }
}

