package com.raana.dairy.inventory.service;

import com.raana.dairy.inventory.dto.requestdto.StockMovementRequest;
import com.raana.dairy.inventory.dto.requestdto.StockTransferRequest;
import com.raana.dairy.inventory.dto.responsedto.StockMovementResponse;

import java.util.List;
import java.util.UUID;

public interface StockMovementService {

    StockMovementResponse recordMovement(StockMovementRequest request);

    List<StockMovementResponse> transferStock(
            StockTransferRequest request);

    List<StockMovementResponse> getAllMovements();

    StockMovementResponse getMovementById(UUID id);

    List<StockMovementResponse> getMovementsBySku(UUID skuId);

    List<StockMovementResponse> getMovementsByLocation(UUID locationId);
}
