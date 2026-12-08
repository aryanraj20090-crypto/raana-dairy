package com.raana.dairy.inventory.dto.responsedto;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.UUID;

public record InventoryBalanceResponse(
        UUID id,
        UUID inventoryLocationId,
        UUID skuId,
        String batchNumber,
        BigDecimal quantity,
        OffsetDateTime updatedAt
) {
}
