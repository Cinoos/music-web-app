
package com.SoundVault.SoundVault.Controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.SoundVault.SoundVault.model.CartItem;
import com.SoundVault.SoundVault.model.product;
import com.SoundVault.SoundVault.service.CartService;
import com.SoundVault.SoundVault.service.ProductService;

@Controller
public class CartController {

    @Autowired
    private CartService cartService;

    @Autowired
    private ProductService productService;

    @GetMapping("/cart")
    public String cart(Authentication authentication, Model model) {

        com.SoundVault.SoundVault.model.User user =(com.SoundVault.SoundVault.model.User) authentication.getPrincipal();

        List<CartItem> cartItems = cartService.getCartItems(user.getId());

        List<product> products = new ArrayList<>();
        double orderTotal = 0.0;

        for (CartItem item : cartItems) {
            product selectedProduct = productService.getProductById(item.getProductId());

            if (selectedProduct != null) {
                products.add(selectedProduct);
                orderTotal += selectedProduct.getPrice() * item.getQuantity();
            }
        }

        model.addAttribute("cartItems", cartItems);
        model.addAttribute("products", products);
        model.addAttribute("orderTotal", orderTotal);

        return "cart";
    }

    @PostMapping("/cart/add")
        public String addToCart(@RequestParam Long productId, @RequestParam int quantity,Authentication authentication,RedirectAttributes redirectAttributes) {

            com.SoundVault.SoundVault.model.User user = (com.SoundVault.SoundVault.model.User) authentication.getPrincipal();

            CartItem item = new CartItem();
            item.setProductId(productId);
            item.setQuantity(quantity);

            cartService.addToCart(user.getId(), item);

            redirectAttributes.addFlashAttribute("workingmsg", "added to cart");

            return "redirect:/cart";
        }

    @PostMapping("/cart/remove")
    public String removeFromCart(@RequestParam Long productId,Authentication authentication) {

        com.SoundVault.SoundVault.model.User user =(com.SoundVault.SoundVault.model.User) authentication.getPrincipal();

        cartService.removeFromCart(user.getId(), productId);

        return "redirect:/cart";
    }
}
