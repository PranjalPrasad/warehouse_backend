package com.pro.SupplyM.repository;

import com.pro.SupplyM.entity.WarehouseEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface WarehouseRepository extends JpaRepository<WarehouseEntity, Long> {
    Optional<WarehouseEntity> findByWarehouseId(String warehouseId);
    boolean existsByWarehouseId(String warehouseId);
}
