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

        Sort sortOrder;
            if (sort.equals("price")) {
                sortOrder = Sort.by("price").ascending();
            } else if (sort.equals("price-desc")) {
                sortOrder = Sort.by("price").descending();
            } else {
                sortOrder = Sort.by("name").ascending();
            }

        Pageable pageable = PageRequest.of(page, 6, sortOrder);

        Page<product> productPage =
                service.searchProducts(name, category, pageable);

        model.addAttribute("products", productPage.getContent());
        model.addAttribute("productPage", productPage);
        model.addAttribute("name", name);
        model.addAttribute("category", category);
        model.addAttribute("sort", sort);

        return "shop";
    }

    @GetMapping("/product/{id}")
    public String productDetails(@PathVariable Long id, Model model) {

        product selectedProduct = service.getProductById(id);
        if (selectedProduct == null) {
            return "redirect:/shop";
        }
        model.addAttribute("product", selectedProduct);
        return "product-details";
    }
    
}
