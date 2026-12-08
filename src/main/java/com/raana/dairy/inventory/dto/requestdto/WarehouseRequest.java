package com.raana.dairy.inventory.dto.requestdto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record WarehouseRequest(

        @NotBlank(message = "Warehouse name is required")
        @Size(max = 150, message = "Warehouse name cannot exceed 150 characters")
        String name,

        @NotBlank(message = "Warehouse code is required")
        @Size(max = 50, message = "Warehouse code cannot exceed 50 characters")
        String code,

        String address

) {
}
