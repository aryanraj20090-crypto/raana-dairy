package com.raana.dairy.inventory.dto.requestdto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;
import java.util.UUID;

public record StockMovementRequest(

        @NotNull
        UUID inventoryLocationId,

        @NotNull
        UUID skuId,

        @NotBlank
        @Size(max = 100)
        String batchNumber,

        @NotBlank
        String movementType,

        @NotNull
        @DecimalMin(value = "0.001")
        BigDecimal quantity,

        @Size(max = 50)
        String referenceType,

        UUID referenceId,

        String notes
) {
}
