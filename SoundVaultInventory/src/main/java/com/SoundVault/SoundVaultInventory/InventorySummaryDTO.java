package com.SoundVault.SoundVaultInventory;

public class InventorySummaryDTO {
    
    private long totalProducts;
    private long totalUnits;

     public InventorySummaryDTO(long totalProducts, long totalUnits) {
        this.totalProducts = totalProducts;
        this.totalUnits = totalUnits;
    }

     public long getTotalProducts() {
        return this.totalProducts;
    }

    public long getTotalUnits() {
        return this.totalUnits;
    }

}
