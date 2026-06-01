package com.pro.SupplyM.service.serviceImpl;

import com.pro.SupplyM.dto.requestdto.WarehousePatchDto;
import com.pro.SupplyM.dto.requestdto.WarehouseRequestDto;
import com.pro.SupplyM.dto.responsedto.WarehouseResponseDto;
import com.pro.SupplyM.entity.WarehouseEntity;
import com.pro.SupplyM.repository.WarehouseRepository;
import com.pro.SupplyM.service.WarehouseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class WarehouseServiceImpl implements WarehouseService {

    @Autowired
    private WarehouseRepository warehouseRepository;

    @Override
    public WarehouseResponseDto createWarehouse(WarehouseRequestDto requestDto) {
        WarehouseEntity entity = new WarehouseEntity();
        entity.setWarehouseId(requestDto.getWarehouseId());
        entity.setName(requestDto.getName());
        entity.setAddress(requestDto.getAddress());
        entity.setType(requestDto.getType());
        entity.setManagerId(requestDto.getManagerId());
        entity.setManagerName(requestDto.getManagerName());
        entity.setManagerRole(requestDto.getManagerRole());
        entity.setManagerEmail(requestDto.getManagerEmail());
        entity.setTotalStockValue(requestDto.getTotalStockValue());
        entity.setTotalQuantity(requestDto.getTotalQuantity());
        entity.setLowStockCount(requestDto.getLowStockCount());
        entity.setExpiryAlertCount(requestDto.getExpiryAlertCount());
        entity.setWarehouseUtilization(requestDto.getWarehouseUtilization());
        entity.setOccupiedBins(requestDto.getOccupiedBins());
        entity.setTotalBins(requestDto.getTotalBins());
        entity.setTodayInward(requestDto.getTodayInward());
        entity.setTodayOutward(requestDto.getTodayOutward());
        entity.setVersion(requestDto.getVersion());
        entity.setTimestamp(LocalDateTime.now());

        WarehouseEntity savedEntity = warehouseRepository.save(entity);
        return convertToResponseDto(savedEntity);
    }

    @Override
    public WarehouseResponseDto updateWarehouse(Long id, WarehouseRequestDto requestDto) {
        WarehouseEntity entity = warehouseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Warehouse not found with id: " + id));

        entity.setName(requestDto.getName());
        entity.setAddress(requestDto.getAddress());
        entity.setType(requestDto.getType());
        entity.setManagerId(requestDto.getManagerId());
        entity.setManagerName(requestDto.getManagerName());
        entity.setManagerRole(requestDto.getManagerRole());
        entity.setManagerEmail(requestDto.getManagerEmail());
        entity.setTotalStockValue(requestDto.getTotalStockValue());
        entity.setTotalQuantity(requestDto.getTotalQuantity());
        entity.setLowStockCount(requestDto.getLowStockCount());
        entity.setExpiryAlertCount(requestDto.getExpiryAlertCount());
        entity.setWarehouseUtilization(requestDto.getWarehouseUtilization());
        entity.setOccupiedBins(requestDto.getOccupiedBins());
        entity.setTotalBins(requestDto.getTotalBins());
        entity.setTodayInward(requestDto.getTodayInward());
        entity.setTodayOutward(requestDto.getTodayOutward());
        entity.setVersion(requestDto.getVersion());
        entity.setTimestamp(LocalDateTime.now());

        WarehouseEntity updatedEntity = warehouseRepository.save(entity);
        return convertToResponseDto(updatedEntity);
    }

    @Override
    public WarehouseResponseDto patchWarehouse(Long id, WarehousePatchDto patchDto) {
        WarehouseEntity entity = warehouseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Warehouse not found with id: " + id));

        if (patchDto.getName() != null) {
            entity.setName(patchDto.getName());
        }
        if (patchDto.getAddress() != null) {
            entity.setAddress(patchDto.getAddress());
        }
        if (patchDto.getManagerName() != null) {
            entity.setManagerName(patchDto.getManagerName());
        }
        if (patchDto.getManagerEmail() != null) {
            entity.setManagerEmail(patchDto.getManagerEmail());
        }
        if (patchDto.getTotalStockValue() != null) {
            entity.setTotalStockValue(patchDto.getTotalStockValue());
        }
        if (patchDto.getTotalQuantity() != null) {
            entity.setTotalQuantity(patchDto.getTotalQuantity());
        }
        if (patchDto.getLowStockCount() != null) {
            entity.setLowStockCount(patchDto.getLowStockCount());
        }
        if (patchDto.getExpiryAlertCount() != null) {
            entity.setExpiryAlertCount(patchDto.getExpiryAlertCount());
        }
        if (patchDto.getWarehouseUtilization() != null) {
            entity.setWarehouseUtilization(patchDto.getWarehouseUtilization());
        }
        if (patchDto.getOccupiedBins() != null) {
            entity.setOccupiedBins(patchDto.getOccupiedBins());
        }
        if (patchDto.getTodayInward() != null) {
            entity.setTodayInward(patchDto.getTodayInward());
        }
        if (patchDto.getTodayOutward() != null) {
            entity.setTodayOutward(patchDto.getTodayOutward());
        }
        entity.setTimestamp(LocalDateTime.now());

        WarehouseEntity updatedEntity = warehouseRepository.save(entity);
        return convertToResponseDto(updatedEntity);
    }

    @Override
    public WarehouseResponseDto getWarehouseById(Long id) {
        WarehouseEntity entity = warehouseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Warehouse not found with id: " + id));
        return convertToResponseDto(entity);
    }

    @Override
    public WarehouseResponseDto getWarehouseByWarehouseId(String warehouseId) {
        WarehouseEntity entity = warehouseRepository.findByWarehouseId(warehouseId)
                .orElseThrow(() -> new RuntimeException("Warehouse not found with warehouseId: " + warehouseId));
        return convertToResponseDto(entity);
    }

    @Override
    public List<WarehouseResponseDto> getAllWarehouses() {
        List<WarehouseEntity> entities = warehouseRepository.findAll();
        List<WarehouseResponseDto> responseDtos = new ArrayList<>();
        for (WarehouseEntity entity : entities) {
            responseDtos.add(convertToResponseDto(entity));
        }
        return responseDtos;
    }

    @Override
    public void deleteWarehouse(Long id) {
        WarehouseEntity entity = warehouseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Warehouse not found with id: " + id));
        warehouseRepository.delete(entity);
    }

    private WarehouseResponseDto convertToResponseDto(WarehouseEntity entity) {
        WarehouseResponseDto responseDto = new WarehouseResponseDto();
        responseDto.setId(entity.getId());
        responseDto.setWarehouseId(entity.getWarehouseId());
        responseDto.setName(entity.getName());
        responseDto.setAddress(entity.getAddress());
        responseDto.setType(entity.getType());
        responseDto.setManagerId(entity.getManagerId());
        responseDto.setManagerName(entity.getManagerName());
        responseDto.setManagerRole(entity.getManagerRole());
        responseDto.setManagerEmail(entity.getManagerEmail());
        responseDto.setTotalStockValue(entity.getTotalStockValue());
        responseDto.setTotalQuantity(entity.getTotalQuantity());
        responseDto.setLowStockCount(entity.getLowStockCount());
        responseDto.setExpiryAlertCount(entity.getExpiryAlertCount());
        responseDto.setWarehouseUtilization(entity.getWarehouseUtilization());
        responseDto.setOccupiedBins(entity.getOccupiedBins());
        responseDto.setTotalBins(entity.getTotalBins());
        responseDto.setTodayInward(entity.getTodayInward());
        responseDto.setTodayOutward(entity.getTodayOutward());
        responseDto.setTimestamp(entity.getTimestamp());
        responseDto.setVersion(entity.getVersion());
        return responseDto;
    }
}
