package com.raana.dairy.inventory.dto.responsedto;

import java.util.UUID;

public record InventoryLocationResponse(
        UUID id,
        UUID warehouseId,
        UUID vendorId,
        String locationType,
        String name,
        boolean active
) {
}
