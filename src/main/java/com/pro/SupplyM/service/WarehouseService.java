package com.pro.SupplyM.service;

import com.pro.SupplyM.dto.requestdto.WarehousePatchDto;
import com.pro.SupplyM.dto.requestdto.WarehouseRequestDto;
import com.pro.SupplyM.dto.responsedto.WarehouseResponseDto;

import java.util.List;

public interface WarehouseService {
    WarehouseResponseDto createWarehouse(WarehouseRequestDto requestDto);
    WarehouseResponseDto updateWarehouse(Long id, WarehouseRequestDto requestDto);
    WarehouseResponseDto patchWarehouse(Long id, WarehousePatchDto patchDto);
    WarehouseResponseDto getWarehouseById(Long id);
    WarehouseResponseDto getWarehouseByWarehouseId(String warehouseId);
    List<WarehouseResponseDto> getAllWarehouses();
    void deleteWarehouse(Long id);
}
