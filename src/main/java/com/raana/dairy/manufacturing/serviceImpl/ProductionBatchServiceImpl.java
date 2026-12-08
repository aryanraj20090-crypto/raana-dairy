
package com.raana.dairy.manufacturing.serviceImpl;

import com.raana.dairy.manufacturing.dto.request.ProductionBatchRequest;
import com.raana.dairy.manufacturing.dto.request.ProductionBatchCompletionRequest;
import com.raana.dairy.manufacturing.dto.response.ProductionBatchResponse;
import com.raana.dairy.manufacturing.entity.ProductionBatch;
import com.raana.dairy.manufacturing.repository.ProductionBatchRepository;
import com.raana.dairy.manufacturing.service.ProductionBatchService;
import com.raana.dairy.inventory.dto.requestdto.StockMovementRequest;
import com.raana.dairy.inventory.entity.InventoryLocation;
import com.raana.dairy.inventory.repository.InventoryLocationRepository;
import com.raana.dairy.inventory.service.StockMovementService;
import com.raana.dairy.product.entity.ProductSku;
import com.raana.dairy.product.repository.ProductSkuRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.List;
import java.util.UUID;

@Service
@Transactional(readOnly = true)
public class ProductionBatchServiceImpl implements ProductionBatchService {

    private final ProductionBatchRepository batchRepository;
    private final ProductSkuRepository skuRepository;
    private final InventoryLocationRepository locationRepository;
    private final StockMovementService stockMovementService;

    public ProductionBatchServiceImpl(
            ProductionBatchRepository batchRepository,
            ProductSkuRepository skuRepository,
            InventoryLocationRepository locationRepository,
            StockMovementService stockMovementService) {
        this.batchRepository = batchRepository;
        this.skuRepository = skuRepository;
        this.locationRepository = locationRepository;
        this.stockMovementService = stockMovementService;
    }

    @Override
    @Transactional
    public ProductionBatchResponse createBatch(ProductionBatchRequest request) {

        if (batchRepository.existsByBatchNumber(request.batchNumber())) {
            throw new IllegalArgumentException(
                    "Batch number already exists: " + request.batchNumber());
        }

        if (request.expiryDate().isBefore(request.manufacturingDate())) {
            throw new IllegalArgumentException(
                    "Expiry date cannot be before manufacturing date");
        }

        if (request.manufacturingDate().isAfter(LocalDate.now())) {
            throw new IllegalArgumentException(
                    "Manufacturing date cannot be in the future");
        }

        ProductSku sku = skuRepository.findById(request.skuId())
                .orElseThrow(() -> new IllegalArgumentException(
                        "SKU not found: " + request.skuId()));

        if (!sku.isActive()) {
            throw new IllegalArgumentException(
                    "Cannot create a batch for an inactive SKU");
        }

        ProductionBatch batch = new ProductionBatch();
        batch.setSku(sku);
        batch.setBatchNumber(request.batchNumber().trim());
        batch.setManufacturingDate(request.manufacturingDate());
        batch.setExpiryDate(request.expiryDate());
        batch.setQuantityProduced(request.quantityProduced());

        return mapToResponse(batchRepository.save(batch));
    }

    @Override
    public ProductionBatchResponse getBatchById(UUID id) {
        return mapToResponse(batchRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Production batch not found: " + id)));
    }

    @Override
    public ProductionBatchResponse getBatchByNumber(String batchNumber) {
        return mapToResponse(batchRepository.findByBatchNumber(batchNumber)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Production batch not found: " + batchNumber)));
    }

    @Override
    public List<ProductionBatchResponse> getAllBatches() {
        return batchRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public List<ProductionBatchResponse> getBatchesBySku(UUID skuId) {
        return batchRepository.findAllBySkuId(skuId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public List<ProductionBatchResponse> getBatchesByStatus(String status) {
        return batchRepository.findAllByStatus(status.toUpperCase())
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    @Transactional
    public ProductionBatchResponse completeBatch(
            UUID id,
            ProductionBatchCompletionRequest request) {

        ProductionBatch batch = batchRepository.findByIdForUpdate(id)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Production batch not found: " + id));

        if ("COMPLETED".equals(batch.getProductionStatus())) {
            throw new IllegalArgumentException(
                    "Production batch is already completed: " + id);
        }

        InventoryLocation location = locationRepository
                .findByIdForUpdate(request.inventoryLocationId())
                .orElseThrow(() -> new IllegalArgumentException(
                        "Inventory location not found: "
                                + request.inventoryLocationId()));

        if (!location.isActive()) {
            throw new IllegalArgumentException(
                    "Inventory location is inactive.");
        }

        if (!"WAREHOUSE".equals(location.getLocationType())) {
            throw new IllegalArgumentException(
                    "Production can only be posted to a WAREHOUSE location.");
        }

        StockMovementRequest movementRequest = new StockMovementRequest(
                location.getId(),
                batch.getSku().getId(),
                batch.getBatchNumber(),
                "STOCK_IN",
                batch.getQuantityProduced(),
                "PRODUCTION_BATCH",
                batch.getId(),
                "Finished goods posted from production batch"
        );

        stockMovementService.recordMovement(movementRequest);

        batch.setProductionStatus("COMPLETED");
        batch.setCompletedAt(OffsetDateTime.now());

        return mapToResponse(batchRepository.save(batch));
    }

    private ProductionBatchResponse mapToResponse(ProductionBatch batch) {
        return new ProductionBatchResponse(
                batch.getId(),
                batch.getSku().getId(),
                batch.getSku().getSkuCode(),
                batch.getBatchNumber(),
                batch.getManufacturingDate(),
                batch.getExpiryDate(),
                batch.getQuantityProduced(),
                batch.getStatus(),
                batch.getProductionStatus(),
                batch.getCompletedAt(),
                batch.getCreatedAt()
        );
    }
}
