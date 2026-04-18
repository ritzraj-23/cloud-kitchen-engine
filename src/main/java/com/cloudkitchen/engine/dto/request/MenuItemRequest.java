package com.cloudkitchen.engine.dto.request;

import lombok.Data;
import java.util.List;

@Data
public class MenuItemRequest {

    private String name;
    private String description;
    private double basePrice;
    private String category;


    private List<RecipeItemRequest> recipe;
}