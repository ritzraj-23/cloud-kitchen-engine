package com.cloudkitchen.engine.service.pricing;

import com.cloudkitchen.engine.model.MenuItem;
import org.springframework.stereotype.Component;

@Component
public class DemandPricingStrategy implements PricingStrategy {

    @Override
    public double getMultiplier(MenuItem item, PricingContext context) {

        Long ordersLastHour = context.getDemandCounters()
                .getOrDefault(item.getId(), 0L);

        return ordersLastHour > 20 ? 1.10 : 1.0;
    }
}
// Increases price by 10% if the item's demand exceeds 20 orders in the last hour; otherwise keeps normal pricing.