package com.SoundVault.SoundVaultInventory.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.SoundVault.SoundVaultInventory.InventorySummaryDTO;
import com.SoundVault.SoundVaultInventory.model.Inventory;
import com.SoundVault.SoundVaultInventory.repo.InventoryRepo;

@Service
public class InventoryService {

    @Autowired
    private InventoryRepo repo;
    
    public List<Inventory>getAllInventory()
    {
        return repo.findAll();
    }

    public Inventory getInventoryById(Long id){
        return repo.findById(id).orElse(null);
    }

    public Inventory saveInventory(Inventory inventory) {
        return repo.save(inventory);
    }

    public void deleteInventory(Long id) {
        repo.deleteById(id);
    }

    public Inventory getInventoryByProductId(Long productId) {
        return repo.findByProductId(productId);
    }

    public InventorySummaryDTO getInventorySummary()
    {
        List<Inventory> inventoryList = repo.findAll();

        int totalProducts = inventoryList.size();
        int totalUnits = 0;

        for(Inventory item:inventoryList)
        {
            totalUnits += item.getQuantity();
        }
        return new InventorySummaryDTO(totalProducts,totalUnits);
    }


}
