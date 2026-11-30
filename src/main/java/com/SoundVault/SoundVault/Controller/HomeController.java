package com.SoundVault.SoundVault.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.SoundVault.SoundVault.model.product;
import com.SoundVault.SoundVault.service.ProductService;

import jakarta.validation.Valid;

@Controller
public class HomeController {

    private final ProductService service;

    public HomeController(ProductService service) {
        this.service = service;
    }

    @GetMapping("/")
    public String home(Model model) {
    model.addAttribute("featuredProducts", service.getTopRatedProducts());
    return "index";
}

    @GetMapping("/product")
    public String productDetails() {
        return "product-details";
    }

    @GetMapping("/cart")
    public String cart() {
        return "cart";
    }

    @GetMapping("/add-product")
    public String addProduct(Model model) {
        model.addAttribute("product", new product());
        return "add-product";
    }

    @PostMapping("/add-product")
    public String processAddProduct(
            @Valid @ModelAttribute("product") product product,
            BindingResult bindingResult
    ) {
        if (bindingResult.hasErrors()) {
            return "add-product";
        }

        service.saveProduct(product);
        return "redirect:/shop";
    }

    @GetMapping("/userlogin")
    public String userlogin() {
        return "userlogin";
    }
}