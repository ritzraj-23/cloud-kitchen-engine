package com.cloudkitchen.engine.service.pricing;

import com.cloudkitchen.engine.model.MenuItem;

public interface PricingStrategy {

    double getMultiplier(MenuItem item, PricingContext context);
}
// Defines a contract for pricing strategies to calculate a price multiplier based on item and context.