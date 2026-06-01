package com.pro.SupplyM.controller;

import com.pro.SupplyM.dto.requestdto.WarehousePatchDto;
import com.pro.SupplyM.dto.requestdto.WarehouseRequestDto;
import com.pro.SupplyM.dto.responsedto.WarehouseResponseDto;
import com.pro.SupplyM.service.WarehouseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/warehouses")
public class WarehouseController {

    @Autowired
    private WarehouseService warehouseService;

    @PostMapping("/create-Warehouse")
    public ResponseEntity<WarehouseResponseDto> createWarehouse(@RequestBody WarehouseRequestDto requestDto) {
        WarehouseResponseDto responseDto = warehouseService.createWarehouse(requestDto);
        return new ResponseEntity<>(responseDto, HttpStatus.CREATED);
    }

    @PutMapping("/update-warehouse/{id}")
    public ResponseEntity<WarehouseResponseDto> updateWarehouse(@PathVariable Long id, @RequestBody WarehouseRequestDto requestDto) {
        WarehouseResponseDto responseDto = warehouseService.updateWarehouse(id, requestDto);
        return ResponseEntity.ok(responseDto);
    }

    @PatchMapping("/patch-warehouse/{id}")
    public ResponseEntity<WarehouseResponseDto> patchWarehouse(@PathVariable Long id, @RequestBody WarehousePatchDto patchDto) {
        WarehouseResponseDto responseDto = warehouseService.patchWarehouse(id, patchDto);
        return ResponseEntity.ok(responseDto);
    }

    @GetMapping("/get-warehouse-by-id/{id}")
    public ResponseEntity<WarehouseResponseDto> getWarehouseById(@PathVariable Long id) {
        WarehouseResponseDto responseDto = warehouseService.getWarehouseById(id);
        return ResponseEntity.ok(responseDto);
    }

    @GetMapping("/get-warehouse-by-warehouse-id/by-warehouse-id/{warehouseId}")
    public ResponseEntity<WarehouseResponseDto> getWarehouseByWarehouseId(@PathVariable String warehouseId) {
        WarehouseResponseDto responseDto = warehouseService.getWarehouseByWarehouseId(warehouseId);
        return ResponseEntity.ok(responseDto);
    }

    @GetMapping("/get-all-warehouses")
    public ResponseEntity<List<WarehouseResponseDto>> getAllWarehouses() {
        List<WarehouseResponseDto> responseDtos = warehouseService.getAllWarehouses();
        return ResponseEntity.ok(responseDtos);
    }

    @DeleteMapping("/delete-warehouse/{id}")
    public ResponseEntity<Void> deleteWarehouse(@PathVariable Long id) {
        warehouseService.deleteWarehouse(id);
        return ResponseEntity.noContent().build();
    }
}
