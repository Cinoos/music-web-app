package com.SoundVault.SoundVault.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.SoundVault.SoundVault.model.product;
import com.SoundVault.SoundVault.repo.ProductRepository;

@Service

public class ProductService {

    private final ProductRepository repo;
    public ProductService(ProductRepository repo) {
        this.repo = repo;
    }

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
    product.setCreatedAt(LocalDateTime.now());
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
