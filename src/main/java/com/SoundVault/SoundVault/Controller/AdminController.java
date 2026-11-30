package com.SoundVault.SoundVault.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.SoundVault.SoundVault.model.product;
import com.SoundVault.SoundVault.service.ProductService;

@Controller
public class AdminController {

    @Autowired 
    private ProductService service;

    @GetMapping("/admin")
    public String adminDashboard(Model model) {
        model.addAttribute("products", service.getAllProducts());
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

        return "edit-product";
    }

    @PostMapping("/admin/products/edit/{id}")
    public String updateProduct(@PathVariable Long id, @ModelAttribute product updatedProduct) {

        product existingProduct = service.getProductById(id);

        existingProduct.setPrice(updatedProduct.getPrice());
        existingProduct.setStock(updatedProduct.getStock());

        service.saveProduct(existingProduct);

        return "redirect:/admin";
    }
}