package com.SoundVault.SoundVault.service;

import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import com.SoundVault.SoundVault.model.CartItem;

@Service
public class CartService {

    @Autowired
    private RestClient restClient;

    public List<CartItem> getCartItems(Long userId) {

        CartItem[] items = restClient.get()
                .uri("http://localhost:8083/api/cart/" + userId)
                .retrieve()
                .body(CartItem[].class);

        return Arrays.asList(items);
    }

    public CartItem addToCart(Long userId, CartItem item) {

        return restClient.post()
                .uri("http://localhost:8083/api/cart/" + userId + "/add")
                .body(item)
                .retrieve()
                .body(CartItem.class);
    }

    public void removeFromCart(Long userId, Long productId) {

        restClient.delete()
                .uri("http://localhost:8083/api/cart/" + userId + "/remove/" + productId)
                .retrieve()
                .toBodilessEntity();
    }
}