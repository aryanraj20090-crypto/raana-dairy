package com.raana.dairy.inventory.controller;

import com.raana.dairy.inventory.dto.requestdto.StockMovementRequest;
import com.raana.dairy.inventory.dto.requestdto.StockTransferRequest;
import com.raana.dairy.inventory.dto.responsedto.StockMovementResponse;
import com.raana.dairy.inventory.service.StockMovementService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/inventory/movements")
public class StockMovementController {

    private final StockMovementService movementService;

    public StockMovementController(
            StockMovementService movementService) {
        this.movementService = movementService;
    }

    @PostMapping
    public ResponseEntity<StockMovementResponse> recordMovement(
            @Valid @RequestBody StockMovementRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(movementService.recordMovement(request));
    }

    @PostMapping("/transfer")
    public ResponseEntity<List<StockMovementResponse>> transferStock(
            @Valid @RequestBody StockTransferRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(movementService.transferStock(request));
    }

    @GetMapping
    public ResponseEntity<List<StockMovementResponse>> getAll() {
        return ResponseEntity.ok(movementService.getAllMovements());
    }

    @GetMapping("/{id}")
    public ResponseEntity<StockMovementResponse> getById(
            @PathVariable UUID id) {
        return ResponseEntity.ok(movementService.getMovementById(id));
    }

    @GetMapping("/sku/{skuId}")
    public ResponseEntity<List<StockMovementResponse>> getBySku(
            @PathVariable UUID skuId) {
        return ResponseEntity.ok(
                movementService.getMovementsBySku(skuId));
    }

    @GetMapping("/location/{locationId}")
    public ResponseEntity<List<StockMovementResponse>> getByLocation(
            @PathVariable UUID locationId) {
        return ResponseEntity.ok(
                movementService.getMovementsByLocation(locationId));
    }
}
