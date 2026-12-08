package com.raana.dairy.inventory.serviceImpl;

import com.raana.dairy.inventory.dto.requestdto.WarehouseRequest;
import com.raana.dairy.inventory.dto.responsedto.WarehouseResponse;
import com.raana.dairy.inventory.entity.InventoryLocation;
import com.raana.dairy.inventory.entity.Warehouse;
import com.raana.dairy.inventory.repository.InventoryLocationRepository;
import com.raana.dairy.inventory.repository.WarehouseRepository;
import com.raana.dairy.inventory.service.WarehouseService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@Transactional
public class WarehouseServiceImpl implements WarehouseService {

    private final WarehouseRepository warehouseRepository;
    private final InventoryLocationRepository inventoryLocationRepository;

    public WarehouseServiceImpl(
            WarehouseRepository warehouseRepository,
            InventoryLocationRepository inventoryLocationRepository
    ) {
        this.warehouseRepository = warehouseRepository;
        this.inventoryLocationRepository = inventoryLocationRepository;
    }

    @Override
    public WarehouseResponse createWarehouse(WarehouseRequest request) {

        String name = request.name().trim();
        String code = request.code().trim().toUpperCase();

        if (warehouseRepository.existsByNameIgnoreCase(name)) {
            throw new IllegalArgumentException("Warehouse name already exists");
        }

        if (warehouseRepository.existsByCodeIgnoreCase(code)) {
            throw new IllegalArgumentException("Warehouse code already exists");
        }

        Warehouse warehouse = new Warehouse();
        warehouse.setName(name);
        warehouse.setCode(code);
        warehouse.setAddress(request.address());

        Warehouse savedWarehouse = warehouseRepository.save(warehouse);

        // Every warehouse must have an inventory location.
        InventoryLocation location = new InventoryLocation();
        location.setWarehouse(savedWarehouse);
        location.setLocationType("WAREHOUSE");
        location.setName(savedWarehouse.getName());

        inventoryLocationRepository.save(location);

        return mapToResponse(savedWarehouse);
    }

    @Override
    @Transactional(readOnly = true)
    public List<WarehouseResponse> getAllWarehouses() {
        return warehouseRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public WarehouseResponse getWarehouseById(UUID id) {
        Warehouse warehouse = getWarehouse(id);
        return mapToResponse(warehouse);
    }

    @Override
    public WarehouseResponse updateWarehouse(
            UUID id,
            WarehouseRequest request
    ) {
        Warehouse warehouse = getWarehouse(id);

        String name = request.name().trim();
        String code = request.code().trim().toUpperCase();

        if (!warehouse.getName().equalsIgnoreCase(name)
                && warehouseRepository.existsByNameIgnoreCase(name)) {
            throw new IllegalArgumentException("Warehouse name already exists");
        }

        if (!warehouse.getCode().equalsIgnoreCase(code)
                && warehouseRepository.existsByCodeIgnoreCase(code)) {
            throw new IllegalArgumentException("Warehouse code already exists");
        }

        warehouse.setName(name);
        warehouse.setCode(code);
        warehouse.setAddress(request.address());

        Warehouse updatedWarehouse = warehouseRepository.save(warehouse);

        // Keep the associated inventory location name synchronized.
        List<InventoryLocation> locations =
                inventoryLocationRepository.findAllByWarehouseId(id);

        locations.forEach(location -> location.setName(name));
        inventoryLocationRepository.saveAll(locations);

        return mapToResponse(updatedWarehouse);
    }

    @Override
    public void deactivateWarehouse(UUID id) {
        Warehouse warehouse = getWarehouse(id);

        if (!warehouse.isActive()) {
            throw new IllegalArgumentException("Warehouse is already inactive");
        }

        warehouse.setActive(false);
        warehouseRepository.save(warehouse);

        List<InventoryLocation> locations =
                inventoryLocationRepository.findAllByWarehouseId(id);

        locations.forEach(location -> location.setActive(false));
        inventoryLocationRepository.saveAll(locations);
    }

    private Warehouse getWarehouse(UUID id) {
        return warehouseRepository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException("Warehouse not found"));
    }

    private WarehouseResponse mapToResponse(Warehouse warehouse) {
        return new WarehouseResponse(
                warehouse.getId(),
                warehouse.getName(),
                warehouse.getCode(),
                warehouse.getAddress(),
                warehouse.isActive(),
                warehouse.getCreatedAt(),
                warehouse.getUpdatedAt()
        );
    }
}
