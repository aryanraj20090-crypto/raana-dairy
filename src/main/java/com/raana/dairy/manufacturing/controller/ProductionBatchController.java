
package com.raana.dairy.manufacturing.controller;
import com.raana.dairy.manufacturing.dto.request.ProductionBatchRequest;
import com.raana.dairy.manufacturing.dto.request.ProductionBatchCompletionRequest;
import com.raana.dairy.manufacturing.dto.response.ProductionBatchResponse;
import com.raana.dairy.manufacturing.service.ProductionBatchService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/manufacturing/batches")
public class ProductionBatchController {

    private final ProductionBatchService batchService;

    public ProductionBatchController(ProductionBatchService batchService) {
        this.batchService = batchService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ProductionBatchResponse createBatch(
            @Valid @RequestBody ProductionBatchRequest request) {
        return batchService.createBatch(request);
    }

    @GetMapping
    public List<ProductionBatchResponse> getAllBatches() {
        return batchService.getAllBatches();
    }

    @GetMapping("/{id}")
    public ProductionBatchResponse getBatchById(@PathVariable UUID id) {
        return batchService.getBatchById(id);
    }

    @GetMapping("/number/{batchNumber}")
    public ProductionBatchResponse getBatchByNumber(
            @PathVariable String batchNumber) {
        return batchService.getBatchByNumber(batchNumber);
    }

    @GetMapping("/sku/{skuId}")
    public List<ProductionBatchResponse> getBatchesBySku(
            @PathVariable UUID skuId) {
        return batchService.getBatchesBySku(skuId);
    }

    @GetMapping("/status/{status}")
    public List<ProductionBatchResponse> getBatchesByStatus(
            @PathVariable String status) {
        return batchService.getBatchesByStatus(status);
    }

    @PostMapping("/{id}/complete")
    public ProductionBatchResponse completeBatch(
            @PathVariable UUID id,
            @Valid @RequestBody ProductionBatchCompletionRequest request) {
        return batchService.completeBatch(id, request);
    }
}
