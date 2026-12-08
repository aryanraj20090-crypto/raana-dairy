package com.raana.dairy.inventory.service;

import com.raana.dairy.inventory.dto.responsedto.InventoryBalanceResponse;

import java.util.List;
import java.util.UUID;

public interface InventoryBalanceService {

    List<InventoryBalanceResponse> getAllBalances();

    InventoryBalanceResponse getBalanceById(UUID id);

    List<InventoryBalanceResponse> getBalancesByLocation(UUID locationId);

    List<InventoryBalanceResponse> getBalancesBySku(UUID skuId);

    List<InventoryBalanceResponse> getBalancesByLocationAndSku(
            UUID locationId, UUID skuId);
}
