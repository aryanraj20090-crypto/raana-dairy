package com.raana.dairy.manufacturing.dto.request;

import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public record ProductionBatchCompletionRequest(
        @NotNull(message = "Inventory location ID is required")
        UUID inventoryLocationId
) {
}
