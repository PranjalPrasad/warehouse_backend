package com.pro.SupplyM.dto.requestdto;

public class WarehousePatchDto {
    private String name;
    private String address;
    private String managerName;
    private String managerEmail;
    private Integer totalStockValue;
    private Integer totalQuantity;
    private Integer lowStockCount;
    private Integer expiryAlertCount;
    private Integer warehouseUtilization;
    private Integer occupiedBins;
    private Integer todayInward;
    private Integer todayOutward;

    public WarehousePatchDto() {}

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

    public String getManagerName() {
        return managerName;
    }

    public void setManagerName(String managerName) {
        this.managerName = managerName;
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
}
