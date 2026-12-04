
package com.raana.dairy.product.dto.responsedto;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.UUID;

public record ProductSkuResponse(
        UUID id,
        UUID productId,
        String productName,
        String skuCode,
        String variantName,
        BigDecimal netQuantity,
        String unitOfMeasure,
        BigDecimal sellingPrice,
        Integer shelfLifeDays,
        boolean active,
        OffsetDateTime createdAt,
        OffsetDateTime updatedAt
) {
}

