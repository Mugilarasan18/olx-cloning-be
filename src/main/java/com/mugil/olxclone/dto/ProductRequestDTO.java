package com.mugil.olxclone.dto;

public class ProductRequestDTO {

    private String title;
    private String description;
    private Double price;
    private String category;
    private String location;
    private String imageUrl;
    private Long userId;

    // Getters
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public Double getPrice() { return price; }
    public String getCategory() { return category; }
    public String getLocation() { return location; }
    public String getImageUrl() { return imageUrl; }
    public Long getUserId() { return userId; }

    // Setters
    public void setTitle(String title) { this.title = title; }
    public void setDescription(String description) { this.description = description; }
    public void setPrice(Double price) { this.price = price; }
    public void setCategory(String category) { this.category = category; }
    public void setLocation(String location) { this.location = location; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }
    public void setUserId(Long userId) { this.userId = userId; }
}