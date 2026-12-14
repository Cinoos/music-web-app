package com.SoundVault.SoundVaultInventory.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.SoundVault.SoundVaultInventory.InventorySummaryDTO;
import com.SoundVault.SoundVaultInventory.model.Inventory;
import com.SoundVault.SoundVaultInventory.service.InventoryService;


@RestController
@RequestMapping("/api/inventory")
public class InventoryController {

    @Autowired
    private InventoryService service;

    @GetMapping
    public List<Inventory> getAllInventory() {
        return service.getAllInventory();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Inventory> getInventoryById(@PathVariable Long id) {

        Inventory inventory = service.getInventoryById(id);

        if (inventory == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(inventory);
    }

    @PostMapping
    public Inventory saveInventory(@RequestBody Inventory inventory) {
        return service.saveInventory(inventory);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteInventory(@PathVariable Long id) {

        Inventory inventory = service.getInventoryById(id);

        if (inventory == null) {
            return ResponseEntity.notFound().build();
        }

        service.deleteInventory(id);

        return ResponseEntity.noContent().build();
    }


    @PutMapping("/{id}")
    public ResponseEntity<Inventory> updateInventory(@PathVariable Long id, @RequestBody Inventory inventory) {

        Inventory existingInventory = service.getInventoryById(id);

        if (existingInventory == null) {
            return ResponseEntity.notFound().build();
        }

        inventory.setId(id);

        return ResponseEntity.ok(service.saveInventory(inventory));
    }


    @GetMapping("/product/{productId}")
    public Inventory getInventoryByProductId(@PathVariable Long productId) {
        return service.getInventoryByProductId(productId);
    }

    @GetMapping("/summary")
    public InventorySummaryDTO getInventorySummary() {
        return service.getInventorySummary();
    }


    
}
