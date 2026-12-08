package com.raana.dairy.inventory.serviceImpl;

import com.raana.dairy.inventory.dto.responsedto.InventoryLocationResponse;
import com.raana.dairy.inventory.entity.InventoryLocation;
import com.raana.dairy.inventory.repository.InventoryLocationRepository;
import com.raana.dairy.inventory.service.InventoryLocationService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@Transactional(readOnly = true)
public class InventoryLocationServiceImpl
        implements InventoryLocationService {

    private final InventoryLocationRepository locationRepository;

    public InventoryLocationServiceImpl(
            InventoryLocationRepository locationRepository) {
        this.locationRepository = locationRepository;
    }

    @Override
    public List<InventoryLocationResponse> getAllLocations() {
        return locationRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public InventoryLocationResponse getLocationById(UUID id) {
        return mapToResponse(getLocation(id));
    }

    @Override
    public List<InventoryLocationResponse> getLocationsByWarehouse(
            UUID warehouseId) {
        return locationRepository.findAllByWarehouseId(warehouseId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public List<InventoryLocationResponse> getLocationsByVendor(
            UUID vendorId) {
        return locationRepository.findAllByVendorId(vendorId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    private InventoryLocation getLocation(UUID id) {
        return locationRepository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Inventory location not found: " + id));
    }

    private InventoryLocationResponse mapToResponse(
            InventoryLocation location) {
        return new InventoryLocationResponse(
                location.getId(),
                location.getWarehouse() == null
                        ? null : location.getWarehouse().getId(),
                location.getVendorId(),
                location.getLocationType(),
                location.getName(),
                location.isActive()
        );
    }
}
