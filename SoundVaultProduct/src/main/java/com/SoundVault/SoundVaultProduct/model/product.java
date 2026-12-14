package com.SoundVault.SoundVaultProduct.model;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

@Entity
public class product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @NotBlank(message = "Product name is required.")
    private String name;

    @NotBlank(message = "Brand is required.")
    private String brand;

    @Positive(message = "Price must be greater than zero.")
    private double price;

    @NotBlank(message = "Category is required.")
    private String category;

    private String image;
    private String description;
    private Double rating;
    private LocalDateTime createdAt;

    public void setId(Long id) {
    this.id = id;
    }

    public Long getId() {
    return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

public double getRating() {
    if (rating == null) {
        return 0.0;
    }

    return rating;
}

public void setRating(double rating) {
    this.rating = rating;
}

public LocalDateTime getCreatedAt() {
    return createdAt;
}

public void setCreatedAt(LocalDateTime createdAt) {
    this.createdAt = createdAt;
}

}
