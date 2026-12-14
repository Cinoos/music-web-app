
package com.SoundVault.SoundVaultProduct.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.SoundVault.SoundVaultProduct.model.product;
import com.SoundVault.SoundVaultProduct.service.ProductService;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    @Autowired
    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }

    @GetMapping
    public List<product> getAllProducts() {
        return service.getAllProducts();
    }

    @GetMapping("/{id}")
    public product getProductById(@PathVariable Long id) {
        return service.getProductById(id);
    }

    @PostMapping
    public product addProduct(@RequestBody product product) {
        return service.saveProduct(product);
    }

    @PutMapping("/{id}")
    public product updateProduct(
            @PathVariable Long id,
            @RequestBody product product) {

        product.setId(id);
        return service.saveProduct(product);
    }

    // Delete a product
    @DeleteMapping("/{id}")
    public void deleteProduct(@PathVariable Long id) {
        service.deleteProduct(id);
    }
}
