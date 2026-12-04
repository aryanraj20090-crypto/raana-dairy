
package com.raana.dairy.product.service;

import com.raana.dairy.product.dto.requestdto.ProductSkuRequest;
import com.raana.dairy.product.dto.responsedto.ProductSkuResponse;

import java.util.List;
import java.util.UUID;

public interface ProductSkuService {

    ProductSkuResponse createSku(ProductSkuRequest request);

    List<ProductSkuResponse> getAllSkus();

    ProductSkuResponse getSkuById(UUID id);

    List<ProductSkuResponse> getSkusByProduct(UUID productId);

    ProductSkuResponse updateSku(UUID id, ProductSkuRequest request);

    void deactivateSku(UUID id);
}

