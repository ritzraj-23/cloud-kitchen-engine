package com.cloudkitchen.engine.service;

import com.cloudkitchen.engine.exception.InsufficientStockException;
import com.cloudkitchen.engine.exception.ResourceNotFoundException;
import com.cloudkitchen.engine.model.Ingredient;
import com.cloudkitchen.engine.model.MenuItem;
import com.cloudkitchen.engine.repository.IngredientRepository;
import com.cloudkitchen.engine.repository.MenuItemRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class InventoryService {

    private final IngredientRepository ingredientRepo;
    private final MenuItemRepository menuRepo;

    @Transactional
    public void checkAndReserve(String menuItemId, int orderQty) {

        MenuItem item = menuRepo.findById(menuItemId)
                .orElseThrow(() -> new ResourceNotFoundException("Menu item not found"));


        Map<String, Ingredient> ingredientMap = new HashMap<>();


        for (MenuItem.RecipeItem r : item.getRecipe()) {

            Ingredient ing = ingredientMap.computeIfAbsent(
                    r.getIngredientId(),
                    id -> ingredientRepo.findById(id)
                            .orElseThrow(() -> new ResourceNotFoundException("Ingredient not found"))
            );

            double required = r.getQuantity() * orderQty;

            if (ing.getQuantity() < required) {
                throw new InsufficientStockException(
                        "Insufficient stock for ingredient: " + ing.getName()
                );
            }
        }


        for (MenuItem.RecipeItem r : item.getRecipe()) {

            Ingredient ing = ingredientMap.get(r.getIngredientId());

            double required = r.getQuantity() * orderQty;

            ing.setQuantity(ing.getQuantity() - required);
        }


        ingredientRepo.saveAll(ingredientMap.values());
    }
}