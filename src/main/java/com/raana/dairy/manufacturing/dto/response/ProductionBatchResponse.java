
package com.raana.dairy.manufacturing.dto.response;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.UUID;

public record ProductionBatchResponse(
        UUID id,
        UUID skuId,
        String skuCode,
        String batchNumber,
        LocalDate manufacturingDate,
        LocalDate expiryDate,
        BigDecimal quantityProduced,
        String status,
        String productionStatus,
        OffsetDateTime completedAt,
        OffsetDateTime createdAt
) {
}
