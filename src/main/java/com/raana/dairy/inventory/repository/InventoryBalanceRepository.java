package com.raana.dairy.inventory.repository;

import com.raana.dairy.inventory.entity.InventoryBalance;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface InventoryBalanceRepository
        extends JpaRepository<InventoryBalance, UUID> {

    List<InventoryBalance> findAllByInventoryLocationId(UUID inventoryLocationId);

    List<InventoryBalance> findAllBySkuId(UUID skuId);

    List<InventoryBalance> findAllByInventoryLocationIdAndSkuId(
            UUID inventoryLocationId,
            UUID skuId
    );

    Optional<InventoryBalance> findByInventoryLocationIdAndSkuIdAndBatchNumber(
            UUID inventoryLocationId,
            UUID skuId,
            String batchNumber
    );

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("""
        SELECT b FROM InventoryBalance b
        WHERE b.inventoryLocation.id = :locationId
        AND b.sku.id = :skuId
        AND b.batchNumber = :batchNumber
        """)
    Optional<InventoryBalance> findForUpdate(
            @Param("locationId") UUID locationId,
            @Param("skuId") UUID skuId,
            @Param("batchNumber") String batchNumber
    );
}
