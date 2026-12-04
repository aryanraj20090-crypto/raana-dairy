
package com.raana.dairy.product.dto;

import java.time.OffsetDateTime;
import java.util.UUID;

public record ProductCategoryResponse(

        UUID id,
        String name,
        String description,
        boolean active,
        OffsetDateTime createdAt,
        OffsetDateTime updatedAt

) {}

