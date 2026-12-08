package com.raana.dairy.inventory.controller;

import com.raana.dairy.inventory.dto.responsedto.InventoryBalanceResponse;
import com.raana.dairy.inventory.service.InventoryBalanceService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/inventory/balances")
public class InventoryBalanceController {

    private final InventoryBalanceService balanceService;

    public InventoryBalanceController(
            InventoryBalanceService balanceService) {
        this.balanceService = balanceService;
    }

    @GetMapping
    public ResponseEntity<List<InventoryBalanceResponse>> getAll() {
        return ResponseEntity.ok(balanceService.getAllBalances());
    }

    @GetMapping("/{id}")
    public ResponseEntity<InventoryBalanceResponse> getById(
            @PathVariable UUID id) {
        return ResponseEntity.ok(balanceService.getBalanceById(id));
    }

    @GetMapping("/location/{locationId}")
    public ResponseEntity<List<InventoryBalanceResponse>> getByLocation(
            @PathVariable UUID locationId) {
        return ResponseEntity.ok(
                balanceService.getBalancesByLocation(locationId));
    }

    @GetMapping("/sku/{skuId}")
    public ResponseEntity<List<InventoryBalanceResponse>> getBySku(
            @PathVariable UUID skuId) {
        return ResponseEntity.ok(
                balanceService.getBalancesBySku(skuId));
    }

    @GetMapping("/location/{locationId}/sku/{skuId}")
    public ResponseEntity<List<InventoryBalanceResponse>> getByLocationAndSku(
            @PathVariable UUID locationId,
            @PathVariable UUID skuId) {
        return ResponseEntity.ok(
                balanceService.getBalancesByLocationAndSku(
                        locationId, skuId));
    }
}
