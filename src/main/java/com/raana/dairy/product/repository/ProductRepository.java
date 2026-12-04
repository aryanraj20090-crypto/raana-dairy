
package com.raana.dairy.product.repository;

import com.raana.dairy.product.entity.Product;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface ProductRepository extends JpaRepository<Product, UUID> {

    boolean existsByNameIgnoreCaseAndCategoryId(String name, UUID categoryId);

    List<Product> findAllByCategoryId(UUID categoryId);

    List<Product> findAllByActiveTrue();

    List<Product> findAllByCategoryIdAndActiveTrue(UUID categoryId);
}

