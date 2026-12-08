
package com.raana.dairy.manufacturing.service;



import com.raana.dairy.manufacturing.dto.request.ProductionBatchRequest;
import com.raana.dairy.manufacturing.dto.request.ProductionBatchCompletionRequest;
import com.raana.dairy.manufacturing.dto.response.ProductionBatchResponse;

import java.util.List;
import java.util.UUID;

public interface ProductionBatchService {

    ProductionBatchResponse createBatch(ProductionBatchRequest request);

    ProductionBatchResponse getBatchById(UUID id);

    ProductionBatchResponse getBatchByNumber(String batchNumber);

    List<ProductionBatchResponse> getAllBatches();

    List<ProductionBatchResponse> getBatchesBySku(UUID skuId);

    List<ProductionBatchResponse> getBatchesByStatus(String status);

    ProductionBatchResponse completeBatch(
            UUID id,
            ProductionBatchCompletionRequest request
    );
}
