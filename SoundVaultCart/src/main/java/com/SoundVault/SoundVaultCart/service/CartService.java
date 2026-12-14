package com.SoundVault.SoundVaultCart.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.SoundVault.SoundVaultCart.model.Cart;
import com.SoundVault.SoundVaultCart.model.CartItem;
import com.SoundVault.SoundVaultCart.repo.CartItemRepo;
import com.SoundVault.SoundVaultCart.repo.CartRepo;

@Service
public class CartService {

    @Autowired
    private CartRepo cartRepo;

    @Autowired
    private  CartItemRepo itemRepo;


    public List<CartItem> getCartItems(Long userId) {

    Cart cart = getOrCreateCart(userId);

    return itemRepo.findByCartId(cart.getId());
}

    public Cart getOrCreateCart(Long userId) {

        Cart cart = cartRepo.findByUserId(userId);

        if (cart == null) {
            cart = new Cart();
            cart.setUserId(userId);
            cart = cartRepo.save(cart);
        }

        return cart;
    }

    public CartItem addToCart(Long userId, Long productId, int quantity) {

    Cart cart = getOrCreateCart(userId);

    CartItem item = itemRepo.findByCartIdAndProductId(
            cart.getId(), productId);

    if (item == null) {
        item = new CartItem();
        item.setCartId(cart.getId());
        item.setProductId(productId);
        item.setQuantity(quantity);
    } else {
        item.setQuantity(item.getQuantity() + quantity);
    }

    return itemRepo.save(item);
}

    public void removeFromCart(Long userId, Long productId) {

    Cart cart = cartRepo.findByUserId(userId);

    if (cart != null) {
        itemRepo.deleteByCartIdAndProductId(cart.getId(), productId);
    }
    }
    

}
