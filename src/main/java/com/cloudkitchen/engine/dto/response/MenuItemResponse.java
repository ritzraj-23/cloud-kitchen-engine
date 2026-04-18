package com.cloudkitchen.engine.dto.response;

import lombok.Data;
import java.time.Instant;
import java.util.List;

@Data
public class MenuItemResponse {

    private String id;
    private String name;
    private String description;
    private String brandId;
    private double basePrice;
    private String category;
    private boolean active;

    private List<RecipeItemResponse> recipe;

    private Instant createdAt;
    private Instant updatedAt;
}