package com.SoundVault.SoundVault.Controller;
import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.SoundVault.SoundVault.model.Inventory;
import com.SoundVault.SoundVault.model.product;
import com.SoundVault.SoundVault.service.ProductService;

@Controller
public class AdminController {

    @Autowired 
    private ProductService service;

    @GetMapping("/admin")
        public String adminDashboard(Model model) {

            model.addAttribute("summary", service.getInventorySummary());

            model.addAttribute("products", service.getAllProducts());

            Map<Long, Inventory> inventories = new HashMap<>();

            for (product p : service.getAllProducts()) {

                Inventory inventory = service.getInventoryByProductId(p.getId());

                inventories.put(p.getId(), inventory);
            }

            model.addAttribute("inventories", inventories);

            return "admin";
        }

    @PostMapping("/admin/products/delete/{id}")
    public String deleteProduct(@PathVariable Long id) {

    System.out.println("DELETE METHOD CALLED: " + id);

    service.deleteProduct(id);

    return "redirect:/admin";
    }

    @GetMapping("/admin/products/edit/{id}")
    public String editProduct(@PathVariable Long id, Model model) {

        model.addAttribute("product", service.getProductById(id));

        Inventory inventory = service.getInventoryByProductId(id);
        model.addAttribute("inventory", inventory);

        return "edit-product";
    }

    @PostMapping("/admin/products/edit/{id}")
        public String updateProduct( @PathVariable Long id, @ModelAttribute product updatedProduct, @RequestParam int quantity) {

            updatedProduct.setId(id);
            service.updateProduct(id, updatedProduct);

            Inventory inventory = service.getInventoryByProductId(id);

            inventory.setQuantity(quantity);

            service.updateInventory(inventory.getId(), inventory);

            return "redirect:/admin";
        }

    @GetMapping("/add-product")
    public String addProduct(Model model) {
        model.addAttribute("product", new product());
        return "add-product";
    }

    @PostMapping("/add-product")
    public String processAddProduct(@ModelAttribute("product") product newProduct,@RequestParam int quantity) {

        product savedProduct = service.saveProduct(newProduct);

        Inventory inventory = new Inventory();
        inventory.setProductId(savedProduct.getId());
        inventory.setProductName(savedProduct.getName());
        inventory.setQuantity(quantity);


        service.saveInventory(inventory);

        return "redirect:/shop";
    }

    

}