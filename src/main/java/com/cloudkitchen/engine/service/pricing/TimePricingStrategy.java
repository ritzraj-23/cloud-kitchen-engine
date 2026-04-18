package com.cloudkitchen.engine.service.pricing;

import com.cloudkitchen.engine.model.MenuItem;
import org.springframework.stereotype.Component;

import java.time.LocalTime;

@Component
public class TimePricingStrategy implements PricingStrategy {

    @Override
    public double getMultiplier(MenuItem item, PricingContext context) {

        LocalTime now = context.getCurrentTime();
        boolean lunch = now.isAfter(LocalTime.of(11, 0)) && now.isBefore(LocalTime.of(14, 0));
        boolean dinner = now.isAfter(LocalTime.of(18, 0)) && now.isBefore(LocalTime.of(21, 0));

        return (lunch || dinner) ? 1.05 : 1.0;
    }
}

// Applies a 5% price increase during peak hours (lunch: 11 AM–2 PM, dinner: 6 PM–9 PM); otherwise returns normal pricing.