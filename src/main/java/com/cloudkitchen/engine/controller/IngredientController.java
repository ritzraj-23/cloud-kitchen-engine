package com.cloudkitchen.engine.controller;
import com.cloudkitchen.engine.dto.request.IngredientRequest;
import com.cloudkitchen.engine.dto.response.IngredientResponse;
import com.cloudkitchen.engine.model.Ingredient;
import com.cloudkitchen.engine.service.IngredientService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/api/v1/ingredients")
public class IngredientController {

    private final IngredientService ingredientService;

    public IngredientController(IngredientService ingredientService) {
        this.ingredientService = ingredientService;
    }

    @PreAuthorize("hasRole('KITCHEN_MANAGER')")
    @PostMapping
    public ResponseEntity<IngredientResponse> create(
            @Valid @RequestBody IngredientRequest request) {

        return ResponseEntity.status(201)
                .body(ingredientService.create(request));
    }

    @GetMapping
    public ResponseEntity<List<IngredientResponse>> getAll() {
        return ResponseEntity.ok(ingredientService.getAll());
    }
}