package com.cloudkitchen.engine.controller;

import com.cloudkitchen.engine.dto.request.MenuItemRequest;
import com.cloudkitchen.engine.dto.response.MenuItemResponse;
import com.cloudkitchen.engine.dto.response.MenuItemWithPriceResponse;
import com.cloudkitchen.engine.model.MenuItem;
import com.cloudkitchen.engine.service.MenuItemService;
import com.cloudkitchen.engine.service.pricing.PricingContext;
import com.cloudkitchen.engine.service.pricing.PricingService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.time.LocalTime;
import java.util.HashMap;
import java.util.List;

@RestController
@RequestMapping("/api/v1/menu")
@RequiredArgsConstructor
public class MenuItemController {

    private final MenuItemService service;
    private final PricingService pricingService;


    @PreAuthorize("hasRole('BRAND_MANAGER')")
    @PostMapping
    public ResponseEntity<MenuItemResponse> create(
            @RequestBody MenuItemRequest request) {

        return ResponseEntity.status(201)
                .body(service.create(request));
    }


    @GetMapping
    public ResponseEntity<List<MenuItemWithPriceResponse>> getByBrand() {


        List<MenuItem> items = service.getByBrandEntity();

        PricingContext context = new PricingContext(
                new HashMap<>(),
                new HashMap<>(),
                LocalTime.now()
        );

        List<MenuItemWithPriceResponse> response = items.stream().map(item -> {

            double dynamicPrice = pricingService.calculatePrice(item, context);

            MenuItemWithPriceResponse res = new MenuItemWithPriceResponse();
            res.setId(item.getId());
            res.setName(item.getName());
            res.setBasePrice(item.getBasePrice());
            res.setDynamicPrice(dynamicPrice);

            return res;

        }).toList();

        return ResponseEntity.ok(response);
    }
}