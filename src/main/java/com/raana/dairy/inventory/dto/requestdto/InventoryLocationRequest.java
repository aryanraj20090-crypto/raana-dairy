package com.raana.dairy.inventory.dto.requestdto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.UUID;

public record InventoryLocationRequest(

        @NotNull
        UUID warehouseId,

        @NotBlank
        @Size(max = 150)
        String name
) {
}
