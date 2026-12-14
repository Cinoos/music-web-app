package com.SoundVault.SoundVault.model;

public class InventorySummaryDTO {

    private int totalProducts;
    private int totalUnits;

    public InventorySummaryDTO() {
    }

    public int getTotalProducts() {
        return totalProducts;
    }

    public void setTotalProducts(int totalProducts) {
        this.totalProducts = totalProducts;
    }

    public int getTotalUnits() {
        return totalUnits;
    }

    public void setTotalUnits(int totalUnits) {
        this.totalUnits = totalUnits;
    }
}
