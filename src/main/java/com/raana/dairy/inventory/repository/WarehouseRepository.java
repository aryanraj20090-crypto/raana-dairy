package com.raana.dairy.inventory.repository;

import com.raana.dairy.inventory.entity.Warehouse;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface WarehouseRepository extends JpaRepository<Warehouse, UUID> {

    boolean existsByCodeIgnoreCase(String code);

    boolean existsByNameIgnoreCase(String name);

    Optional<Warehouse> findByCodeIgnoreCase(String code);

    List<Warehouse> findAllByActiveTrue();
}
