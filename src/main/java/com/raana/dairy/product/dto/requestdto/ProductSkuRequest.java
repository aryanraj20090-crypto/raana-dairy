
package com.raana.dairy.product.dto.requestdto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;
import java.util.UUID;

public record ProductSkuRequest(

        @NotNull(message = "Product ID is required")
        UUID productId,

        @NotBlank(message = "SKU code is required")
        @Size(max = 50, message = "SKU code cannot exceed 50 characters")
        String skuCode,

        @NotBlank(message = "Variant name is required")
        @Size(max = 100, message = "Variant name cannot exceed 100 characters")
        String variantName,

        @NotNull(message = "Net quantity is required")
        @Positive(message = "Net quantity must be greater than zero")
        BigDecimal netQuantity,

        @NotBlank(message = "Unit of measure is required")
        @Size(max = 20, message = "Unit of measure cannot exceed 20 characters")
        String unitOfMeasure,

        @NotNull(message = "Selling price is required")
        @DecimalMin(value = "0.00", message = "Selling price cannot be negative")
        BigDecimal sellingPrice,

        @Positive(message = "Shelf life must be greater than zero")
        Integer shelfLifeDays
) {
}

