package com.cloudkitchen.engine.dto.request;

import lombok.Data;

@Data
public class IngredientRequest {
    private String name;
    private double quantity;
    private double maxCapacity;
    private double lowStockThreshold;
    private String unit;
}