package com.raana.dairy.inventory.service;

import com.raana.dairy.inventory.dto.requestdto.WarehouseRequest;
import com.raana.dairy.inventory.dto.responsedto.WarehouseResponse;

import java.util.List;
import java.util.UUID;

public interface WarehouseService {

    WarehouseResponse createWarehouse(WarehouseRequest request);

    List<WarehouseResponse> getAllWarehouses();

    WarehouseResponse getWarehouseById(UUID id);

    WarehouseResponse updateWarehouse(UUID id, WarehouseRequest request);

    void deactivateWarehouse(UUID id);
}
