package com.SoundVault.SoundVault.Controller;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import com.SoundVault.SoundVault.model.Inventory;
import com.SoundVault.SoundVault.model.product;
import com.SoundVault.SoundVault.service.ProductService;

@Controller 
public class ProductController {
    private final ProductService service;

    public ProductController(ProductService service) {
    this.service = service;
    }

    @GetMapping("/shop")
    public String shop(
            @RequestParam(defaultValue = "") String name,
            @RequestParam(defaultValue = "") String category,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "name") String sort,
            Model model) {

        Sort sorting;

        if (sort.equals("price")) {
            sorting = Sort.by("price").ascending();
        }
        else if (sort.equals("price-desc")) {
            sorting = Sort.by("price").descending();
        }
        else {
            sorting = Sort.by("name").ascending();
        }

        Pageable pageable = PageRequest.of(page, 8, sorting);

        Page<product> products = service.searchProducts(name, category, pageable);

        model.addAttribute("productPage", products);
        model.addAttribute("name", name);
        model.addAttribute("category", category);
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", products.getTotalPages());
        model.addAttribute("sort", sort);

        return "shop";
    }

    
    @GetMapping("/product/{id}")
    public String productDetails(@PathVariable Long id, Model model) {

        product selectedProduct = service.getProductById(id);

        if (selectedProduct == null) {
            return "redirect:/shop";
        }

        System.out.println("PRODUCT ID BEING REQUESTED: " + id);

        Inventory inventory = service.getInventoryByProductId(id);

        System.out.println("INVENTORY RESULT: " + inventory);

        System.out.println("INVENTORY IS NULL: " + (inventory == null));

        if (inventory != null) {
            System.out.println("PRODUCT ID: " + inventory.getProductId());
            System.out.println("QUANTITY: " + inventory.getQuantity());
        }

        model.addAttribute("product", selectedProduct);
        model.addAttribute("inventory", inventory);

        return "product-details";
    }

    
}
