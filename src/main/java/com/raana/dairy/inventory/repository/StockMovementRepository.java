package com.raana.dairy.inventory.repository;

import com.raana.dairy.inventory.entity.StockMovement;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface StockMovementRepository
        extends JpaRepository<StockMovement, UUID> {

    List<StockMovement> findAllBySkuId(UUID skuId);

    List<StockMovement> findAllByInventoryLocationId(
            UUID inventoryLocationId
    );

    List<StockMovement> findAllBySkuIdAndInventoryLocationId(
            UUID skuId,
            UUID inventoryLocationId
    );

    List<StockMovement> findAllByReferenceTypeAndReferenceId(
            String referenceType,
            UUID referenceId
    );
}
