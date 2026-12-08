package com.raana.dairy.inventory.dto.requestdto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;
import java.util.UUID;

public record StockTransferRequest(

        @NotNull
        UUID sourceLocationId,

        @NotNull
        UUID destinationLocationId,

        @NotNull
        UUID skuId,

        @NotBlank
        @Size(max = 100)
        String batchNumber,

        @NotNull
        @DecimalMin(value = "0.001")
        BigDecimal quantity,

        String notes
) {
}
