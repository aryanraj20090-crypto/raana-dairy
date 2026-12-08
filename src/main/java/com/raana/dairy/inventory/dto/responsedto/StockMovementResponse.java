package com.raana.dairy.inventory.dto.responsedto;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.UUID;

public record StockMovementResponse(
        UUID id,
        UUID skuId,
        UUID inventoryLocationId,
        String movementType,
        String batchNumber,
        BigDecimal quantity,
        String referenceType,
        UUID referenceId,
        String notes,
        OffsetDateTime createdAt
) {
}
