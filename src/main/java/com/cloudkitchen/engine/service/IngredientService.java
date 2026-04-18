package com.cloudkitchen.engine.service;

import com.cloudkitchen.engine.dto.request.IngredientRequest;
import com.cloudkitchen.engine.dto.response.IngredientResponse;
import com.cloudkitchen.engine.exception.ResourceNotFoundException;
import com.cloudkitchen.engine.exception.UnauthorizedBrandAccessException;
import com.cloudkitchen.engine.model.Ingredient;
import com.cloudkitchen.engine.model.User;
import com.cloudkitchen.engine.model.enums.Role;
import com.cloudkitchen.engine.repository.IngredientRepository;
import com.cloudkitchen.engine.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class IngredientService {

    private final IngredientRepository ingredientRepository;
    private final UserRepository userRepository;

    public IngredientResponse create(IngredientRequest request) {

        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String userId = auth.getName();

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        if (user.getRole() != Role.KITCHEN_MANAGER) {
            throw new UnauthorizedBrandAccessException(
                    "Only Kitchen Manager can create ingredients"
            );
        }

        // DTO → Entity
        Ingredient ingredient = new Ingredient();
        ingredient.setName(request.getName());
        ingredient.setQuantity(request.getQuantity());
        ingredient.setMaxCapacity(request.getMaxCapacity());
        ingredient.setLowStockThreshold(request.getLowStockThreshold());
        ingredient.setUnit(request.getUnit());

        ingredient.setBrandId(user.getBrandId());
        ingredient.setActive(true);
        ingredient.setCreatedAt(Instant.now());
        ingredient.setUpdatedAt(Instant.now());

        Ingredient saved = ingredientRepository.save(ingredient);

        return mapToResponse(saved);
    }

    public List<IngredientResponse> getAll() {
        return ingredientRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    private IngredientResponse mapToResponse(Ingredient ingredient) {
        IngredientResponse res = new IngredientResponse();
        res.setId(ingredient.getId());
        res.setName(ingredient.getName());
        res.setBrandId(ingredient.getBrandId());
        res.setQuantity(ingredient.getQuantity());
        res.setMaxCapacity(ingredient.getMaxCapacity());
        res.setLowStockThreshold(ingredient.getLowStockThreshold());
        res.setUnit(ingredient.getUnit());
        res.setActive(ingredient.isActive());
        res.setCreatedAt(ingredient.getCreatedAt());
        res.setUpdatedAt(ingredient.getUpdatedAt());
        return res;
    }
}