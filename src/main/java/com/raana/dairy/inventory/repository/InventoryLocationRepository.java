package com.raana.dairy.inventory.repository;

import com.raana.dairy.inventory.entity.InventoryLocation;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface InventoryLocationRepository
        extends JpaRepository<InventoryLocation, UUID> {

    List<InventoryLocation> findAllByWarehouseId(UUID warehouseId);

    List<InventoryLocation> findAllByVendorId(UUID vendorId);

    List<InventoryLocation> findAllByLocationType(String locationType);

    List<InventoryLocation> findAllByActiveTrue();

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("""
        SELECT l FROM InventoryLocation l
        WHERE l.id = :id
        """)
    Optional<InventoryLocation> findByIdForUpdate(
            @Param("id") UUID id
    );
}
