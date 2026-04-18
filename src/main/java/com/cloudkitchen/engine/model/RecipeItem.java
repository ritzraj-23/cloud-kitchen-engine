package com.cloudkitchen.engine.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class RecipeItem {

    private String ingredientId;
    private double quantity; // amount required per item
    private String unit; // kg, liter, piece

}