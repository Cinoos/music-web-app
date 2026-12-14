package com.SoundVault.SoundVault.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.SoundVault.SoundVault.service.ProductService;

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

    @GetMapping("/userlogin")
    public String userlogin() {
        return "userlogin";
    }

    @GetMapping("/about")
    public String about(Model model) {
        return "about";
    }
}