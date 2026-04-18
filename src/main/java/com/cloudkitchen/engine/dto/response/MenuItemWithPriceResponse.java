package com.cloudkitchen.engine.dto.response;

import lombok.Data;

@Data
public class MenuItemWithPriceResponse {

    private String id;
    private String name;
    private double basePrice;
    private double dynamicPrice;
}