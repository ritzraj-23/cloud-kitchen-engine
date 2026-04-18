package com.cloudkitchen.engine.dto.response;

import lombok.Data;
import java.time.Instant;

@Data
public class IngredientResponse {
    private String id;
    private String name;
    private String brandId;
    private double quantity;
    private double maxCapacity;
    private double lowStockThreshold;
    private String unit;
    private boolean active;
    private Instant createdAt;
    private Instant updatedAt;
}