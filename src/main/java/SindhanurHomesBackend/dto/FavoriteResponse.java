package SindhanurHomesBackend.dto;

import java.time.LocalDateTime;

public class FavoriteResponse {

    private Long id;
    private Long propertyId;
    private String title;
    private String description;
    private String location;
    private Double price;
    private String propertyType;
    private String propertyStatus;
    private Integer bedrooms;
    private Integer bathrooms;
    private Double area;
    private String imageUrl;
    private LocalDateTime createdAt;

    public FavoriteResponse() {
    }

    public FavoriteResponse(
            Long id,
            Long propertyId,
            String title,
            String description,
            String location,
            Double price,
            String propertyType,
            String propertyStatus,
            Integer bedrooms,
            Integer bathrooms,
            Double area,
            String imageUrl,
            LocalDateTime createdAt) {

        this.id = id;
        this.propertyId = propertyId;
        this.title = title;
        this.description = description;
        this.location = location;
        this.price = price;
        this.propertyType = propertyType;
        this.propertyStatus = propertyStatus;
        this.bedrooms = bedrooms;
        this.bathrooms = bathrooms;
        this.area = area;
        this.imageUrl = imageUrl;
        this.createdAt = createdAt;
    }

    public Long getId() {
        return id;
    }

    public Long getPropertyId() {
        return propertyId;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public String getLocation() {
        return location;
    }

    public Double getPrice() {
        return price;
    }

    public String getPropertyType() {
        return propertyType;
    }

    public String getPropertyStatus() {
        return propertyStatus;
    }

    public Integer getBedrooms() {
        return bedrooms;
    }

    public Integer getBathrooms() {
        return bathrooms;
    }

    public Double getArea() {
        return area;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}