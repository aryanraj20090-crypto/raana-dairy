package com.raana.dairy.inventory.serviceImpl;

import com.raana.dairy.inventory.dto.requestdto.StockMovementRequest;
import com.raana.dairy.inventory.dto.requestdto.StockTransferRequest;
import com.raana.dairy.inventory.dto.responsedto.StockMovementResponse;
import com.raana.dairy.inventory.entity.InventoryBalance;
import com.raana.dairy.inventory.entity.InventoryLocation;
import com.raana.dairy.inventory.entity.StockMovement;
import com.raana.dairy.inventory.repository.InventoryBalanceRepository;
import com.raana.dairy.inventory.repository.InventoryLocationRepository;
import com.raana.dairy.inventory.repository.StockMovementRepository;
import com.raana.dairy.inventory.service.StockMovementService;
import com.raana.dairy.product.entity.ProductSku;
import com.raana.dairy.product.repository.ProductSkuRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.Set;
import java.util.UUID;

@Service
@Transactional
public class StockMovementServiceImpl implements StockMovementService {

    private static final Set<String> INCREASE_TYPES = Set.of(
            "OPENING_STOCK",
            "STOCK_IN",
            "RETURN_IN",
            "ADJUSTMENT_IN"
    );

    private static final Set<String> DECREASE_TYPES = Set.of(
            "STOCK_OUT",
            "DAMAGE",
            "EXPIRY",
            "ADJUSTMENT_OUT"
    );

    private final StockMovementRepository movementRepository;
    private final InventoryBalanceRepository balanceRepository;
    private final InventoryLocationRepository locationRepository;
    private final ProductSkuRepository skuRepository;

    public StockMovementServiceImpl(
            StockMovementRepository movementRepository,
            InventoryBalanceRepository balanceRepository,
            InventoryLocationRepository locationRepository,
            ProductSkuRepository skuRepository) {
        this.movementRepository = movementRepository;
        this.balanceRepository = balanceRepository;
        this.locationRepository = locationRepository;
        this.skuRepository = skuRepository;
    }

    @Override
    public StockMovementResponse recordMovement(
            StockMovementRequest request) {

        String type = request.movementType()
                .trim()
                .toUpperCase();

        if (!INCREASE_TYPES.contains(type)
                && !DECREASE_TYPES.contains(type)) {
            throw new IllegalArgumentException(
                    "Unsupported movement type. Use the transfer endpoint "
                            + "for stock transfers.");
        }

        InventoryLocation location = getActiveLocation(
                request.inventoryLocationId());

        ProductSku sku = getActiveSku(request.skuId());

        InventoryBalance balance = getOrCreateBalance(
                location,
                sku,
                request.batchNumber().trim());

        updateQuantity(balance, request.quantity(), type);

        balanceRepository.save(balance);

        StockMovement movement = createMovement(
                sku,
                location,
                type,
                request.batchNumber().trim(),
                request.quantity(),
                request.referenceType(),
                request.referenceId(),
                request.notes()
        );

        return mapToResponse(movementRepository.save(movement));
    }

    @Override
    public List<StockMovementResponse> transferStock(
            StockTransferRequest request) {

        if (request.sourceLocationId()
                .equals(request.destinationLocationId())) {
            throw new IllegalArgumentException(
                    "Source and destination locations must be different.");
        }

        // Acquire locks in a consistent order to reduce deadlock risk.
        UUID sourceId = request.sourceLocationId();
        UUID destinationId = request.destinationLocationId();
        UUID firstId = sourceId.compareTo(destinationId) < 0
                ? sourceId : destinationId;

        UUID secondId = firstId.equals(sourceId)
                ? destinationId : sourceId;

        InventoryLocation firstLocation = getActiveLocation(firstId);
        InventoryLocation secondLocation = getActiveLocation(secondId);

        InventoryLocation source = firstId.equals(sourceId)
                ? firstLocation : secondLocation;
        InventoryLocation destination = firstId.equals(destinationId)
                ? firstLocation : secondLocation;

        ProductSku sku = getActiveSku(request.skuId());
        String batchNumber = request.batchNumber().trim();

        InventoryBalance firstBalance = getOrCreateBalance(
                firstLocation, sku, batchNumber);

        InventoryBalance secondBalance = getOrCreateBalance(
                secondLocation, sku, batchNumber);

        InventoryBalance sourceBalance =
                firstId.equals(sourceId) ? firstBalance : secondBalance;

        InventoryBalance destinationBalance =
                firstId.equals(destinationId) ? firstBalance : secondBalance;

        updateQuantity(sourceBalance, request.quantity(), "STOCK_OUT");
        updateQuantity(destinationBalance, request.quantity(), "STOCK_IN");

        balanceRepository.saveAll(
                List.of(sourceBalance, destinationBalance));

        UUID transferReference = UUID.randomUUID();

        StockMovement outgoing = createMovement(
                sku,
                source,
                "TRANSFER_OUT",
                batchNumber,
                request.quantity(),
                "STOCK_TRANSFER",
                transferReference,
                request.notes()
        );

        StockMovement incoming = createMovement(
                sku,
                destination,
                "TRANSFER_IN",
                batchNumber,
                request.quantity(),
                "STOCK_TRANSFER",
                transferReference,
                request.notes()
        );

        List<StockMovement> saved = movementRepository.saveAll(
                List.of(outgoing, incoming));

        return saved.stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<StockMovementResponse> getAllMovements() {
        return movementRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public StockMovementResponse getMovementById(UUID id) {
        StockMovement movement = movementRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Stock movement not found: " + id));

        return mapToResponse(movement);
    }

    @Override
    @Transactional(readOnly = true)
    public List<StockMovementResponse> getMovementsBySku(UUID skuId) {
        return movementRepository.findAllBySkuId(skuId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<StockMovementResponse> getMovementsByLocation(
            UUID locationId) {
        return movementRepository
                .findAllByInventoryLocationId(locationId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    private InventoryLocation getActiveLocation(UUID id) {
        InventoryLocation location = locationRepository.findByIdForUpdate(id)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Inventory location not found: " + id));

        if (!location.isActive()) {
            throw new IllegalArgumentException(
                    "Inventory location is inactive.");
        }

        return location;
    }

    private ProductSku getActiveSku(UUID id) {
        ProductSku sku = skuRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Product SKU not found: " + id));

        if (!sku.isActive()) {
            throw new IllegalArgumentException("Product SKU is inactive.");
        }

        return sku;
    }

    private InventoryBalance getOrCreateBalance(
            InventoryLocation location,
            ProductSku sku,
            String batchNumber) {

        return balanceRepository.findForUpdate(
                        location.getId(),
                        sku.getId(),
                        batchNumber)
                .orElseGet(() -> {
                    InventoryBalance balance = new InventoryBalance();
                    balance.setInventoryLocation(location);
                    balance.setSku(sku);
                    balance.setBatchNumber(batchNumber);
                    balance.setQuantity(BigDecimal.ZERO);
                    return balance;
                });
    }

    private void updateQuantity(
            InventoryBalance balance,
            BigDecimal quantity,
            String movementType) {

        BigDecimal current = balance.getQuantity();

        if (current == null) {
            current = BigDecimal.ZERO;
        }

        if (INCREASE_TYPES.contains(movementType)
                || movementType.equals("STOCK_IN")) {
            balance.setQuantity(current.add(quantity));
            return;
        }

        if (DECREASE_TYPES.contains(movementType)
                || movementType.equals("STOCK_OUT")) {

            if (current.compareTo(quantity) < 0) {
                throw new IllegalArgumentException(
                        "Insufficient stock. Available: "
                                + current + ", requested: " + quantity);
            }

            balance.setQuantity(current.subtract(quantity));
            return;
        }

        throw new IllegalArgumentException(
                "Unsupported balance movement: " + movementType);
    }

    private StockMovement createMovement(
            ProductSku sku,
            InventoryLocation location,
            String movementType,
            String batchNumber,
            BigDecimal quantity,
            String referenceType,
            UUID referenceId,
            String notes) {

        StockMovement movement = new StockMovement();
        movement.setSku(sku);
        movement.setInventoryLocation(location);
        movement.setMovementType(movementType);
        movement.setBatchNumber(batchNumber);
        movement.setQuantity(quantity);
        movement.setReferenceType(referenceType);
        movement.setReferenceId(referenceId);
        movement.setNotes(notes);

        return movement;
    }

    private StockMovementResponse mapToResponse(
            StockMovement movement) {

        return new StockMovementResponse(
                movement.getId(),
                movement.getSku().getId(),
                movement.getInventoryLocation().getId(),
                movement.getMovementType(),
                movement.getBatchNumber(),
                movement.getQuantity(),
                movement.getReferenceType(),
                movement.getReferenceId(),
                movement.getNotes(),
                movement.getCreatedAt()
        );
    }
}
