package com.cloudkitchen.engine.service.pricing;

import com.cloudkitchen.engine.model.MenuItem;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PricingService {

    private final List<PricingStrategy> strategies;

    public PricingService(List<PricingStrategy> strategies) {
        this.strategies = strategies;
    }

    public double calculatePrice(MenuItem item, PricingContext context) {

        double multiplier = 1.0;

        for (PricingStrategy strategy : strategies) {
            multiplier *= strategy.getMultiplier(item, context);
        }

        return item.getBasePrice() * multiplier;
    }
}
// Calculates final price by applying all pricing strategies and multiplying their respective multipliers with the base price.