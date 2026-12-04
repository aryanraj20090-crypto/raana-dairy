
package com.raana.dairy.product.repository;

import com.raana.dairy.product.entity.ProductSku;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface ProductSkuRepository extends JpaRepository<ProductSku, UUID> {

    boolean existsBySkuCodeIgnoreCase(String skuCode);

    List<ProductSku> findAllByProductId(UUID productId);

    List<ProductSku> findAllByProductIdAndActiveTrue(UUID productId);

    List<ProductSku> findAllByActiveTrue();

    boolean existsBySkuCodeIgnoreCaseAndIdNot(String skuCode, UUID id);
}
