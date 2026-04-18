package com.cloudkitchen.engine.dto.response;

import lombok.Data;

@Data
public class RecipeItemResponse {

    private String ingredientId;
    private double quantity;
    private String unit;
}