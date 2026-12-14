package com.SoundVault.SoundVault.service;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import com.SoundVault.SoundVault.model.Inventory;
import com.SoundVault.SoundVault.model.InventorySummaryDTO;
import com.SoundVault.SoundVault.model.product;

@Service

public class ProductService {

    @Autowired
    private  RestClient restClient;

    public List<product> getAllProducts() {
        product[] products = restClient.get()
        .uri("http://localhost:8082/api/products")
        .retrieve()
        .body(product[].class);

    return Arrays.asList(products);
    }

//COME BACK TO THIS
    // public List<product> getTopRatedProducts() {
    //     return repo.findTop4ByOrderByRatingDesc();
    // }
    public List<product> getTopRatedProducts() {

        List<product> products = getAllProducts();

        return products.stream()
                .sorted(Comparator.comparing(product::getRating).reversed())
                .limit(4)
                .collect(Collectors.toList());
    }

    public product getProductById(Long id) {
        product p = restClient.get()
                .uri("http://localhost:8082/api/products/"+id)
                .retrieve()
                .body(product.class);
        return p;
    
}

    public product saveProduct(product product) {
    product p = restClient.post()
                .uri("http://localhost:8082/api/products")
                .body(product)
                .retrieve()
                .body(product.class);
        return p;
    }

    //COME BACK TO THIS
    // public Page<product> searchProducts(String name, String category, Pageable pageable) {
    //     return repo.findByNameContainingIgnoreCaseAndCategoryContainingIgnoreCase(
    //             name, category, pageable
    //     );
    // }
    public Page<product> searchProducts(String name, String category, Pageable pageable) {

        List<product> products = getAllProducts();

        List<product> filteredProducts = products.stream()
                .filter(p -> p.getName().toLowerCase().contains(name.toLowerCase()))
                .filter(p -> p.getCategory().toLowerCase().contains(category.toLowerCase()))
                .collect(Collectors.toList());

        if (pageable.getSort().isSorted()) {
            String sortField = pageable.getSort().iterator().next().getProperty();
            if (sortField.equals("price")) {
                if (pageable.getSort().iterator().next().isDescending()) {
                    filteredProducts.sort(Comparator.comparing(product::getPrice).reversed());
                } else {
                    filteredProducts.sort(Comparator.comparing(product::getPrice));
                }
            }
            else {
                filteredProducts.sort(Comparator.comparing(product::getName));
            }
        }

        int start = (int) pageable.getOffset();
        int end = Math.min(start + pageable.getPageSize(), filteredProducts.size());
        List<product> pageContent = filteredProducts.subList(start, end);

        return new PageImpl<>(pageContent, pageable, filteredProducts.size());
    }

    public product updateProduct(Long id, product product) {
    return restClient.put()
            .uri("http://localhost:8082/api/products/" + id)
            .body(product)
            .retrieve()
            .body(product.class);
    }

    public void deleteProduct(Long id) {
    restClient.delete()
            .uri("http://localhost:8082/api/products/" + id)
            .retrieve()
            .toBodilessEntity();
    }


    public Inventory getInventoryByProductId(Long productId) {

        Inventory inventory = restClient.get()
                .uri("http://localhost:8081/api/inventory/product/" + productId)
                .retrieve()
                .body(Inventory.class);

        return inventory;
    }

    public Inventory updateInventory(Long id, Inventory inventory) {

    return restClient.put()
            .uri("http://localhost:8081/api/inventory/" + id)
            .body(inventory)
            .retrieve()
            .body(Inventory.class);
    }

    public Inventory saveInventory(Inventory inventory) {
    return restClient.post()
            .uri("http://localhost:8081/api/inventory")
            .body(inventory)
            .retrieve()
            .body(Inventory.class);
    }


    public InventorySummaryDTO getInventorySummary() {
        return restClient.get()
                .uri("http://localhost:8081/api/inventory/summary")
                .retrieve()
                .body(InventorySummaryDTO.class);
    }


}
