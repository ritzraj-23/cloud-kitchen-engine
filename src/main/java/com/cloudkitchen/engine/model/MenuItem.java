package com.cloudkitchen.engine.model;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;
import java.util.List;

@Document(collection = "menu_items")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class MenuItem {

    @Id
    private String id;

    private String name;
    private String description;
    private String brandId;

    private double basePrice;
    private String category;
    private boolean active;

    private List<RecipeItem> recipe;

    private Instant createdAt;
    private Instant updatedAt;

    @Data
    public static class RecipeItem {
        private String ingredientId;
        private double quantity;
        private String unit;
    }
}