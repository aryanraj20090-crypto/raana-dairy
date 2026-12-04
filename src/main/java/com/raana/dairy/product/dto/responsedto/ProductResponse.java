
package com.raana.dairy.product.dto.responsedto;

import java.time.OffsetDateTime;
import java.util.UUID;

public record ProductResponse(

        UUID id,

        UUID categoryId,

        String categoryName,

        String name,

        String description,

        boolean active,

        OffsetDateTime createdAt,

        OffsetDateTime updatedAt

) {}

