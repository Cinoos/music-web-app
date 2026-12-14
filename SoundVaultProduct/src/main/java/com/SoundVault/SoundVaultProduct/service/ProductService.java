package com.SoundVault.SoundVaultProduct.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.SoundVault.SoundVaultProduct.model.product;
import com.SoundVault.SoundVaultProduct.repo.ProductRepository;

@Service

public class ProductService {

    @Autowired
    private ProductRepository repo;

    public List<product> getAllProducts() {
    return repo.findAll();
    }

    public List<product> getTopRatedProducts() {
        return repo.findTop4ByOrderByRatingDesc();
    }

    public product getProductById(Long id) {
    return repo.findById(id).orElse(null);
}

    public product saveProduct(product product) {
        if (product.getId() == null) {
            product.setCreatedAt(LocalDateTime.now());
        }

        return repo.save(product);
    }

    public Page<product> searchProducts(String name, String category, Pageable pageable) {
        return repo.findByNameContainingIgnoreCaseAndCategoryContainingIgnoreCase(
                name, category, pageable
        );
    }
    public void deleteProduct(Long id) {
    repo.deleteById(id);
    }

}
