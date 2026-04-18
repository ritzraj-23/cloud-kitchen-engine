package com.cloudkitchen.engine.service;

import com.cloudkitchen.engine.dto.request.MenuItemRequest;
import com.cloudkitchen.engine.dto.request.RecipeItemRequest;
import com.cloudkitchen.engine.dto.response.MenuItemResponse;
import com.cloudkitchen.engine.dto.response.RecipeItemResponse;
import com.cloudkitchen.engine.exception.ResourceNotFoundException;
import com.cloudkitchen.engine.exception.UnauthorizedBrandAccessException;
import com.cloudkitchen.engine.model.MenuItem;
import com.cloudkitchen.engine.model.User;
import com.cloudkitchen.engine.model.enums.Role;
import com.cloudkitchen.engine.repository.MenuItemRepository;
import com.cloudkitchen.engine.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;

@Service
@RequiredArgsConstructor
public class MenuItemService {

    private final MenuItemRepository repository;
    private final UserRepository userRepository;


    public MenuItemResponse create(MenuItemRequest request) {

        String userId = SecurityContextHolder.getContext()
                .getAuthentication()
                .getName();

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        if (user.getRole() != Role.BRAND_MANAGER) {
            throw new UnauthorizedBrandAccessException(
                    "Only Brand Manager can create menu"
            );
        }


        MenuItem item = new MenuItem();
        item.setName(request.getName());
        item.setDescription(request.getDescription());
        item.setBasePrice(request.getBasePrice());
        item.setCategory(request.getCategory());


        item.setBrandId(user.getBrandId());
        item.setActive(true);
        item.setCreatedAt(Instant.now());
        item.setUpdatedAt(Instant.now());


        if (request.getRecipe() != null) {
            item.setRecipe(
                    request.getRecipe()
                            .stream()
                            .map(this::mapToRecipeEntity)
                            .toList()
            );
        }

        MenuItem saved = repository.save(item);

        return mapToResponse(saved);
    }


    public List<MenuItem> getByBrandEntity() {

        String userId = SecurityContextHolder.getContext()
                .getAuthentication()
                .getName();

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        return repository.findByBrandId(user.getBrandId());
    }


    public List<MenuItemResponse> getByBrand() {

        return getByBrandEntity()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }


    private MenuItemResponse mapToResponse(MenuItem item) {

        MenuItemResponse res = new MenuItemResponse();

        res.setId(item.getId());
        res.setName(item.getName());
        res.setDescription(item.getDescription());
        res.setBrandId(item.getBrandId());
        res.setBasePrice(item.getBasePrice());
        res.setCategory(item.getCategory());
        res.setActive(item.isActive());
        res.setCreatedAt(item.getCreatedAt());
        res.setUpdatedAt(item.getUpdatedAt());

        if (item.getRecipe() != null) {
            res.setRecipe(
                    item.getRecipe()
                            .stream()
                            .map(this::mapToRecipeResponse)
                            .toList()
            );
        }

        return res;
    }


    private MenuItem.RecipeItem mapToRecipeEntity(RecipeItemRequest req) {

        MenuItem.RecipeItem r = new MenuItem.RecipeItem();

        r.setIngredientId(req.getIngredientId());
        r.setQuantity(req.getQuantity());
        r.setUnit(req.getUnit());

        return r;
    }
    private RecipeItemResponse mapToRecipeResponse(MenuItem.RecipeItem item) {

        RecipeItemResponse r = new RecipeItemResponse();

        r.setIngredientId(item.getIngredientId());
        r.setQuantity(item.getQuantity());
        r.setUnit(item.getUnit());

        return r;
    }
}