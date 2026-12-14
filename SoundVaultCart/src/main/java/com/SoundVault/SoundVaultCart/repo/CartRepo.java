package com.SoundVault.SoundVaultCart.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.SoundVault.SoundVaultCart.model.Cart;

@Repository
public interface  CartRepo  extends JpaRepository<Cart, Long> {
    Cart findByUserId(Long userId);
    
}
