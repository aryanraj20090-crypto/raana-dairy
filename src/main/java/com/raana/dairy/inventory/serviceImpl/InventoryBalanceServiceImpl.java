package com.raana.dairy.inventory.serviceImpl;

import com.raana.dairy.inventory.dto.responsedto.InventoryBalanceResponse;
import com.raana.dairy.inventory.entity.InventoryBalance;
import com.raana.dairy.inventory.repository.InventoryBalanceRepository;
import com.raana.dairy.inventory.service.InventoryBalanceService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@Transactional(readOnly = true)
public class InventoryBalanceServiceImpl
        implements InventoryBalanceService {

    private final InventoryBalanceRepository balanceRepository;

    public InventoryBalanceServiceImpl(
            InventoryBalanceRepository balanceRepository) {
        this.balanceRepository = balanceRepository;
    }

    @Override
    public List<InventoryBalanceResponse> getAllBalances() {
        return balanceRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public InventoryBalanceResponse getBalanceById(UUID id) {
        InventoryBalance balance = balanceRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Inventory balance not found: " + id));

        return mapToResponse(balance);
    }

    @Override
    public List<InventoryBalanceResponse> getBalancesByLocation(
            UUID locationId) {
        return balanceRepository
                .findAllByInventoryLocationId(locationId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public List<InventoryBalanceResponse> getBalancesBySku(UUID skuId) {
        return balanceRepository.findAllBySkuId(skuId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public List<InventoryBalanceResponse> getBalancesByLocationAndSku(
            UUID locationId, UUID skuId) {
        return balanceRepository
                .findAllByInventoryLocationIdAndSkuId(locationId, skuId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    private InventoryBalanceResponse mapToResponse(
            InventoryBalance balance) {
        return new InventoryBalanceResponse(
                balance.getId(),
                balance.getInventoryLocation().getId(),
                balance.getSku().getId(),
                balance.getBatchNumber(),
                balance.getQuantity(),
                balance.getUpdatedAt()
        );
    }
}
