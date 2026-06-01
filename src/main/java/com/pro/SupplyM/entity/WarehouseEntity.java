package com.pro.SupplyM.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "warehouse")
public class WarehouseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String warehouseId;

    private String name;
    private String address;
    private String type;
    private String managerId;
    private String managerName;
    private String managerRole;
    private String managerEmail;
    private Integer totalStockValue;
    private Integer totalQuantity;
    private Integer lowStockCount;
    private Integer expiryAlertCount;
    private Integer warehouseUtilization;
    private Integer occupiedBins;
    private Integer totalBins;
    private Integer todayInward;
    private Integer todayOutward;
    private LocalDateTime timestamp;
    private String version;

    public WarehouseEntity() {}

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getWarehouseId() {
        return warehouseId;
    }

    public void setWarehouseId(String warehouseId) {
        this.warehouseId = warehouseId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getManagerId() {
        return managerId;
    }

    public void setManagerId(String managerId) {
        this.managerId = managerId;
    }

    public String getManagerName() {
        return managerName;
    }

    public void setManagerName(String managerName) {
        this.managerName = managerName;
    }

    public String getManagerRole() {
        return managerRole;
    }

    public void setManagerRole(String managerRole) {
        this.managerRole = managerRole;
    }

    public String getManagerEmail() {
        return managerEmail;
    }

    public void setManagerEmail(String managerEmail) {
        this.managerEmail = managerEmail;
    }

    public Integer getTotalStockValue() {
        return totalStockValue;
    }

    public void setTotalStockValue(Integer totalStockValue) {
        this.totalStockValue = totalStockValue;
    }

    public Integer getTotalQuantity() {
        return totalQuantity;
    }

    public void setTotalQuantity(Integer totalQuantity) {
        this.totalQuantity = totalQuantity;
    }

    public Integer getLowStockCount() {
        return lowStockCount;
    }

    public void setLowStockCount(Integer lowStockCount) {
        this.lowStockCount = lowStockCount;
    }

    public Integer getExpiryAlertCount() {
        return expiryAlertCount;
    }

    public void setExpiryAlertCount(Integer expiryAlertCount) {
        this.expiryAlertCount = expiryAlertCount;
    }

    public Integer getWarehouseUtilization() {
        return warehouseUtilization;
    }

    public void setWarehouseUtilization(Integer warehouseUtilization) {
        this.warehouseUtilization = warehouseUtilization;
    }

    public Integer getOccupiedBins() {
        return occupiedBins;
    }

    public void setOccupiedBins(Integer occupiedBins) {
        this.occupiedBins = occupiedBins;
    }

    public Integer getTotalBins() {
        return totalBins;
    }

    public void setTotalBins(Integer totalBins) {
        this.totalBins = totalBins;
    }

    public Integer getTodayInward() {
        return todayInward;
    }

    public void setTodayInward(Integer todayInward) {
        this.todayInward = todayInward;
    }

    public Integer getTodayOutward() {
        return todayOutward;
    }

    public void setTodayOutward(Integer todayOutward) {
        this.todayOutward = todayOutward;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

    public String getVersion() {
        return version;
    }

    public void setVersion(String version) {
        this.version = version;
    }
}
