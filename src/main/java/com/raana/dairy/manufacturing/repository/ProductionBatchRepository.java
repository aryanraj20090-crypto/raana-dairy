package com.raana.dairy.manufacturing.repository;

import com.raana.dairy.manufacturing.entity.ProductionBatch;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ProductionBatchRepository
        extends JpaRepository<ProductionBatch, UUID> {

    Optional<ProductionBatch> findByBatchNumber(String batchNumber);

    boolean existsByBatchNumber(String batchNumber);

    List<ProductionBatch> findAllBySkuId(UUID skuId);

    List<ProductionBatch> findAllByStatus(String status);

    List<ProductionBatch> findAllByExpiryDateBefore(LocalDate date);

    List<ProductionBatch> findAllByExpiryDateBetween(
            LocalDate startDate,
            LocalDate endDate
    );

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("""
        SELECT batch FROM ProductionBatch batch
        WHERE batch.id = :id
        """)
    Optional<ProductionBatch> findByIdForUpdate(
            @Param("id") UUID id
    );
}
