package com.raana.dairy.inventory.controller;

import com.raana.dairy.inventory.dto.responsedto.InventoryLocationResponse;
import com.raana.dairy.inventory.service.InventoryLocationService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/inventory/locations")
public class InventoryLocationController {

    private final InventoryLocationService locationService;

    public InventoryLocationController(
            InventoryLocationService locationService) {
        this.locationService = locationService;
    }

    @GetMapping
    public ResponseEntity<List<InventoryLocationResponse>> getAll() {
        return ResponseEntity.ok(locationService.getAllLocations());
    }

    @GetMapping("/{id}")
    public ResponseEntity<InventoryLocationResponse> getById(
            @PathVariable UUID id) {
        return ResponseEntity.ok(locationService.getLocationById(id));
    }

    @GetMapping("/warehouse/{warehouseId}")
    public ResponseEntity<List<InventoryLocationResponse>> getByWarehouse(
            @PathVariable UUID warehouseId) {
        return ResponseEntity.ok(
                locationService.getLocationsByWarehouse(warehouseId));
    }

    @GetMapping("/vendor/{vendorId}")
    public ResponseEntity<List<InventoryLocationResponse>> getByVendor(
            @PathVariable UUID vendorId) {
        return ResponseEntity.ok(
                locationService.getLocationsByVendor(vendorId));
    }
}
