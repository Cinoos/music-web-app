package com.SoundVault.SoundVaultCart.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.SoundVault.SoundVaultCart.model.CartItem;
import com.SoundVault.SoundVaultCart.service.CartService;


@RestController
@RequestMapping("/api/cart")
public class CartController {   

    @Autowired
    private CartService cartService;

    @GetMapping("/{userId}")
    public List<CartItem> getCartItems(@PathVariable Long userId) {
        return cartService.getCartItems(userId);
    }

    @PostMapping("/{userId}/add")
    public CartItem addToCart(
            @PathVariable Long userId,
            @RequestBody CartItem item) {

        return cartService.addToCart(
                userId,
                item.getProductId(),
                item.getQuantity()
        );
    }

    @DeleteMapping("/{userId}/remove/{productId}")
    public void removeFromCart(
            @PathVariable Long userId,
            @PathVariable Long productId) {

        cartService.removeFromCart(userId, productId);
    }
}
