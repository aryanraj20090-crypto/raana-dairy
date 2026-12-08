package com.raana.dairy.inventory.dto.responsedto;

import java.time.OffsetDateTime;
import java.util.UUID;

public record WarehouseResponse(

        UUID id,

        String name,

        String code,

        String address,

        boolean active,

        OffsetDateTime createdAt,

        OffsetDateTime updatedAt

) {
}
