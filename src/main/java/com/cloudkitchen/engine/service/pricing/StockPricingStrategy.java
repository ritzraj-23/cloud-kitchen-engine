package com.cloudkitchen.engine.service.pricing;

import com.cloudkitchen.engine.model.Ingredient;
import com.cloudkitchen.engine.model.MenuItem;
import org.springframework.stereotype.Component;

@Component
public class StockPricingStrategy implements PricingStrategy {

    @Override
    public double getMultiplier(MenuItem item, PricingContext context) {

        if (item.getRecipe() == null || item.getRecipe().isEmpty()) {
            return 1.0;
        }

        for (MenuItem.RecipeItem r : item.getRecipe()) {

            Ingredient ing = context.getIngredientMap()
                    .get(r.getIngredientId());

            if (ing == null) continue;

            double percent = ing.getQuantity() / ing.getMaxCapacity();

            if (percent < 0.3) {
                return 1.15;
            }
        }

        return 1.0;
    }
}