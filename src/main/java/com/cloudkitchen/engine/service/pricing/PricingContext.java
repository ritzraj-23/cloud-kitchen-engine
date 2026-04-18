package com.cloudkitchen.engine.service.pricing;

import com.cloudkitchen.engine.model.Ingredient;

import java.time.LocalTime;
import java.util.Map;

public class PricingContext {

    private final Map<String, Ingredient> ingredientMap;
    private final Map<String, Long> demandCounters;
    private final LocalTime currentTime;

    public PricingContext(Map<String, Ingredient> ingredientMap,
                          Map<String, Long> demandCounters,
                          LocalTime currentTime) {
        this.ingredientMap = ingredientMap;
        this.demandCounters = demandCounters;
        this.currentTime = currentTime;
    }

    public Map<String, Ingredient> getIngredientMap() {
        return ingredientMap;
    }

    public Map<String, Long> getDemandCounters() {
        return demandCounters;
    }

    public LocalTime getCurrentTime() {
        return currentTime;
    }
}
// Holds all dynamic data (ingredients, demand, and current time) required by pricing strategies to calculate price adjustments.