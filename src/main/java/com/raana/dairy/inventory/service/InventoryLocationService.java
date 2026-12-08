package com.raana.dairy.inventory.service;

import com.raana.dairy.inventory.dto.responsedto.InventoryLocationResponse;

import java.util.List;
import java.util.UUID;

public interface InventoryLocationService {

    List<InventoryLocationResponse> getAllLocations();

    InventoryLocationResponse getLocationById(UUID id);

    List<InventoryLocationResponse> getLocationsByWarehouse(UUID warehouseId);

    List<InventoryLocationResponse> getLocationsByVendor(UUID vendorId);
}
