package com.SoundVault.SoundVaultInventory.repo;
import org.springframework.data.jpa.repository.JpaRepository;

import com.SoundVault.SoundVaultInventory.model.Inventory;

public interface  InventoryRepo extends JpaRepository<Inventory,Long>{
    Inventory findByProductId(Long productId);
    
}
