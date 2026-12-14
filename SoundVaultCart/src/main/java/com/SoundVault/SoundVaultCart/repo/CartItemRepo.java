package com.SoundVault.SoundVaultCart.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.SoundVault.SoundVaultCart.model.CartItem;

import org.springframework.transaction.annotation.Transactional;

@Repository
public interface CartItemRepo extends JpaRepository<CartItem, Long> {
    List<CartItem> findByCartId(Long cartId);

    CartItem findByCartIdAndProductId(Long cartId, Long productId);
    
    @Transactional
    void deleteByCartIdAndProductId(Long cartId, Long productId);
}
