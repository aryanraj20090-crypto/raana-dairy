
package com.raana.dairy.product.controller;

import com.raana.dairy.product.dto.requestdto.ProductSkuRequest;
import com.raana.dairy.product.dto.responsedto.ProductSkuResponse;
import com.raana.dairy.product.service.ProductSkuService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/skus")
public class ProductSkuController {

    private final ProductSkuService productSkuService;

    public ProductSkuController(ProductSkuService productSkuService) {
        this.productSkuService = productSkuService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ProductSkuResponse createSku(
            @Valid @RequestBody ProductSkuRequest request) {
        return productSkuService.createSku(request);
    }

    @GetMapping
    public List<ProductSkuResponse> getAllSkus() {
        return productSkuService.getAllSkus();
    }

    @GetMapping("/{id}")
    public ProductSkuResponse getSkuById(@PathVariable UUID id) {
        return productSkuService.getSkuById(id);
    }

    @GetMapping("/product/{productId}")
    public List<ProductSkuResponse> getSkusByProduct(
            @PathVariable UUID productId) {
        return productSkuService.getSkusByProduct(productId);
    }

    @PutMapping("/{id}")
    public ProductSkuResponse updateSku(
            @PathVariable UUID id,
            @Valid @RequestBody ProductSkuRequest request) {
        return productSkuService.updateSku(id, request);
    }

    @PatchMapping("/{id}/deactivate")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deactivateSku(@PathVariable UUID id) {
        productSkuService.deactivateSku(id);
    }
}
