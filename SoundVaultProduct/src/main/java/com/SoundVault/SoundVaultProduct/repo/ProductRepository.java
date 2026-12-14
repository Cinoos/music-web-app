package com.SoundVault.SoundVaultProduct.repo;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.SoundVault.SoundVaultProduct.model.product;


@Repository 
public interface ProductRepository extends JpaRepository<product, Long> {
    List<product> findTop4ByOrderByRatingDesc();

    Page<product> findByNameContainingIgnoreCaseAndCategoryContainingIgnoreCase(
        String name,
        String category,
        Pageable pageable
);

}