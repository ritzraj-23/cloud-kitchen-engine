package com.cloudkitchen.engine.dto.request;

import lombok.Data;

@Data
public class RecipeItemRequest {

    private String ingredientId;
    private double quantity;
    private String unit;
}